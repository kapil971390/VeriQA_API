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
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * JSONPlaceholder API Test Suite
 * Demonstrates comprehensive API testing scenarios for client presentation
 */
@Epic("API Testing Framework")
@Feature("JSONPlaceholder API Tests")
public class JSONPlaceholderAPITests {

    @BeforeClass
    @Step("Setup API Base Configuration")
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test(priority = 1)
    @Story("User Management API")
    @Description("Verify GET /users endpoint returns list of users")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetAllUsers() {
        given()
            .header("Content-Type", "application/json")
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("size()", greaterThan(0))
            .body("[0].id", notNullValue())
            .body("[0].name", notNullValue())
            .body("[0].email", notNullValue());
    }

    @Test(priority = 2)
    @Story("User Management API")
    @Description("Verify GET /users/{id} returns specific user details with enhanced validation")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetUserById() {
        int userId = 1;
        
        Response response = given()
            .pathParam("id", userId)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", equalTo(userId))
            .body("name", notNullValue())
            .body("username", notNullValue())
            .body("email", notNullValue())
            .body("address", notNullValue())
            .body("phone", notNullValue())
            .body("website", notNullValue())
            .body("company", notNullValue())
            .extract().response();

        // Enhanced validation using utility classes
        ResponseValidator.validateResponseTime(response, 3000);
        ResponseValidator.validateRequiredFields(response, "id", "name", "email", "username");
        ResponseValidator.validateEmailFormat(response, "email");
        ResponseValidator.validateIdField(response, "id");

        // Additional validation
        String userName = response.jsonPath().getString("name");
        Assert.assertNotNull(userName, "User name should not be null");
        Assert.assertTrue(userName.length() > 0, "User name should not be empty");
    }

    @Test(priority = 3)
    @Story("Posts Management API")
    @Description("Verify POST /posts creates new post successfully")
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateNewPost() {
        String requestBody = "{\n" +
            "  \"title\": \"VeriQA API Test Post\",\n" +
            "  \"body\": \"This is a test post created by VeriQA API testing framework\",\n" +
            "  \"userId\": 1\n" +
            "}";

        Response response = given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .contentType(ContentType.JSON)
            .body("title", equalTo("VeriQA API Test Post"))
            .body("body", containsString("VeriQA API testing framework"))
            .body("userId", equalTo(1))
            .body("id", notNullValue())
            .extract().response();

        // Verify the created post ID
        int postId = response.jsonPath().getInt("id");
        Assert.assertTrue(postId > 0, "Post ID should be greater than 0");
    }

    @Test(priority = 4)
    @Story("Posts Management API")
    @Description("Verify PUT /posts/{id} updates existing post")
    @Severity(SeverityLevel.NORMAL)
    public void testUpdatePost() {
        int postId = 1;
        String updateBody = "{\n" +
            "  \"id\": " + postId + ",\n" +
            "  \"title\": \"Updated Post Title by VeriQA\",\n" +
            "  \"body\": \"Updated post body content\",\n" +
            "  \"userId\": 1\n" +
            "}";

        given()
            .contentType(ContentType.JSON)
            .pathParam("id", postId)
            .body(updateBody)
        .when()
            .put("/posts/{id}")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", equalTo(postId))
            .body("title", equalTo("Updated Post Title by VeriQA"))
            .body("body", equalTo("Updated post body content"))
            .body("userId", equalTo(1));
    }

    @Test(priority = 5)
    @Story("Posts Management API")
    @Description("Verify DELETE /posts/{id} removes post successfully")
    @Severity(SeverityLevel.NORMAL)
    public void testDeletePost() {
        int postId = 1;

        given()
            .pathParam("id", postId)
        .when()
            .delete("/posts/{id}")
        .then()
            .statusCode(200);
    }

    @Test(priority = 6)
    @Story("Error Handling")
    @Description("Verify API returns 404 for non-existent user")
    @Severity(SeverityLevel.NORMAL)
    public void testGetNonExistentUser() {
        int nonExistentUserId = 999999;

        given()
            .pathParam("id", nonExistentUserId)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(404);
    }

    @Test(priority = 7)
    @Story("Data Validation")
    @Description("Verify user data contains required fields and proper formats")
    @Severity(SeverityLevel.CRITICAL)
    public void testUserDataValidation() {
        given()
            .pathParam("id", 1)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(200)
            .body("id", instanceOf(Integer.class))
            .body("name", instanceOf(String.class))
            .body("username", instanceOf(String.class))
            .body("email", matchesPattern(".+@.+\\..+"))
            .body("address.street", instanceOf(String.class))
            .body("address.city", instanceOf(String.class))
            .body("address.zipcode", instanceOf(String.class))
            .body("address.geo.lat", instanceOf(String.class))
            .body("address.geo.lng", instanceOf(String.class))
            .body("phone", instanceOf(String.class))
            .body("website", instanceOf(String.class))
            .body("company.name", instanceOf(String.class));
    }

    @Test(priority = 8)
    @Story("Performance Testing")
    @Description("Verify API response time is within acceptable limits")
    @Severity(SeverityLevel.MINOR)
    public void testAPIResponseTime() {
        given()
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .time(lessThan(5000L)); // 5 seconds max response time
    }
}
