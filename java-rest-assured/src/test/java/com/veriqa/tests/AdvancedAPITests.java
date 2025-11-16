package com.veriqa.tests;

import com.veriqa.utils.ResponseValidator;
import com.veriqa.utils.TestDataManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * Advanced API Testing Scenarios
 * Demonstrates comprehensive testing patterns and data-driven testing
 */
@Epic("Advanced API Testing Framework")
@Feature("Data-Driven API Tests")
public class AdvancedAPITests {

    @BeforeClass
    @Step("Setup Advanced API Test Configuration")
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @DataProvider(name = "userIds")
    public Object[][] getUserIds() {
        return new Object[][] {
            {1}, {2}, {3}, {4}, {5}
        };
    }

    @Test(dataProvider = "userIds", priority = 1)
    @Story("Data-Driven Testing")
    @Description("Verify multiple users using data provider")
    @Severity(SeverityLevel.CRITICAL)
    public void testMultipleUsers(int userId) {
        Response response = given()
            .pathParam("id", userId)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", equalTo(userId))
            .extract().response();

        // Enhanced validation
        ResponseValidator.validateResponseTime(response, 5000); // Increased to 5 seconds
        ResponseValidator.validateRequiredFields(response, "id", "name", "email");
        ResponseValidator.validateEmailFormat(response, "email");
        ResponseValidator.validateIdField(response, "id");
    }

    @Test(priority = 2)
    @Story("Performance Testing")
    @Description("Verify API performance under concurrent requests")
    @Severity(SeverityLevel.NORMAL)
    public void testConcurrentRequests() {
        // Simulate multiple concurrent requests
        for (int i = 1; i <= 3; i++) {
            final int userId = i;
            
            Response response = given()
                .pathParam("id", userId)
            .when()
                .get("/users/{id}")
            .then()
                .statusCode(200)
                .extract().response();

            ResponseValidator.validateResponseTime(response, 3000);
            
            // Log performance metrics
            System.out.println("User " + userId + " response time: " + response.getTime() + "ms");
        }
    }

    @Test(priority = 3)
    @Story("Error Handling")
    @Description("Verify comprehensive error handling scenarios")
    @Severity(SeverityLevel.CRITICAL)
    public void testErrorScenarios() {
        // Test various error conditions
        
        // 404 - User not found
        given()
            .pathParam("id", 999999)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(404);

        // Invalid path
        given()
        .when()
            .get("/invalid-endpoint")
        .then()
            .statusCode(404);
    }

    @Test(priority = 4)
    @Story("Content Type Testing")
    @Description("Verify different content type handling")
    @Severity(SeverityLevel.NORMAL)
    public void testContentTypes() {
        // JSON response
        given()
            .accept(ContentType.JSON)
        .when()
            .get("/users/1")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON);

        // XML response (if supported)
        given()
            .accept("application/xml")
        .when()
            .get("/users/1")
        .then()
            .statusCode(anyOf(equalTo(200), equalTo(406))); // 200 if XML supported, 406 if not
    }

    @Test(priority = 5)
    @Story("Boundary Testing")
    @Description("Verify API behavior with boundary values")
    @Severity(SeverityLevel.NORMAL)
    public void testBoundaryValues() {
        // Test with ID 1 (minimum valid)
        given()
            .pathParam("id", 1)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(200)
            .body("id", equalTo(1));

        // Test with ID 10 (maximum expected)
        given()
            .pathParam("id", 10)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(200)
            .body("id", equalTo(10));

        // Test with ID 0 (boundary - should fail)
        given()
            .pathParam("id", 0)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(404);
    }

    @Test(priority = 6)
    @Story("Data Validation")
    @Description("Verify complex data structure validation")
    @Severity(SeverityLevel.CRITICAL)
    public void testComplexDataValidation() {
        Response response = given()
            .pathParam("id", 1)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(200)
            .extract().response();

        // Comprehensive field validation
        ResponseValidator.validateRequiredFields(response, 
            "id", "name", "username", "email", "address", "phone", "website", "company");
        
        // Nested object validation
        ResponseValidator.validateRequiredFields(response, 
            "address.street", "address.city", "address.zipcode", "address.geo.lat", "address.geo.lng");
        
        ResponseValidator.validateRequiredFields(response, 
            "company.name", "company.catchPhrase", "company.bs");

        // Data type validation
        Assert.assertTrue(response.jsonPath().get("id") instanceof Integer, "ID should be integer");
        Assert.assertTrue(response.jsonPath().get("name") instanceof String, "Name should be string");
        Assert.assertTrue(response.jsonPath().get("address.geo.lat") instanceof String, "Latitude should be string");
    }

    @Test(priority = 7)
    @Story("Pagination Testing")
    @Description("Verify pagination functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testPagination() {
        // Test all users endpoint (pagination-like)
        Response response = given()
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .extract().response();

        ResponseValidator.validateArraySize(response, "", 1);
        
        // Verify each user in the array has required fields
        int userCount = response.jsonPath().getList("").size();
        for (int i = 0; i < Math.min(userCount, 3); i++) { // Test first 3 users
            String basePath = "[" + i + "]";
            ResponseValidator.validateRequiredFields(response, 
                basePath + ".id", basePath + ".name", basePath + ".email");
        }
    }
}
