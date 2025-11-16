package com.veriqa.tests;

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
 * ReqRes API Test Suite
 * Demonstrates advanced API testing scenarios with different HTTP methods
 */
@Epic("API Testing Framework")
@Feature("ReqRes API Tests")
public class ReqResAPITests {

    @BeforeClass
    @Step("Setup ReqRes API Base Configuration")
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        // Note: ReqRes.in API is now requiring authentication for some endpoints
        // These tests may need to be updated based on current API requirements
    }

    @Test(priority = 1)
    @Story("User Registration")
    @Description("Verify successful user registration with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testSuccessfulRegistration() {
        String registrationPayload = "{\n" +
            "  \"email\": \"eve.holt@reqres.in\",\n" +
            "  \"password\": \"pistol\"\n" +
            "}";

        Response response = given()
            .contentType(ContentType.JSON)
            .body(registrationPayload)
        .when()
            .post("/api/register")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", notNullValue())
            .body("token", notNullValue())
            .extract().response();

        // Additional validations
        int userId = response.jsonPath().getInt("id");
        String token = response.jsonPath().getString("token");
        
        Assert.assertTrue(userId > 0, "User ID should be positive");
        Assert.assertNotNull(token, "Token should not be null");
        Assert.assertTrue(token.length() > 0, "Token should not be empty");
    }

    @Test(priority = 2)
    @Story("User Registration")
    @Description("Verify registration fails with missing password")
    @Severity(SeverityLevel.CRITICAL)
    public void testRegistrationWithoutPassword() {
        String incompletePayload = "{\n" +
            "  \"email\": \"sydney@fife\"\n" +
            "}";

        given()
            .contentType(ContentType.JSON)
            .body(incompletePayload)
        .when()
            .post("/api/register")
        .then()
            .statusCode(400)
            .contentType(ContentType.JSON)
            .body("error", equalTo("Missing password"));
    }

    @Test(priority = 3)
    @Story("User Authentication")
    @Description("Verify successful login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testSuccessfulLogin() {
        String loginPayload = "{\n" +
            "  \"email\": \"eve.holt@reqres.in\",\n" +
            "  \"password\": \"cityslicka\"\n" +
            "}";

        Response response = given()
            .contentType(ContentType.JSON)
            .body(loginPayload)
        .when()
            .post("/api/login")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("token", notNullValue())
            .extract().response();

        String authToken = response.jsonPath().getString("token");
        Assert.assertNotNull(authToken, "Authentication token should be present");
    }

    @Test(priority = 4)
    @Story("User Authentication")
    @Description("Verify login fails with invalid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginWithoutPassword() {
        String invalidPayload = "{\n" +
            "  \"email\": \"peter@klaven\"\n" +
            "}";

        given()
            .contentType(ContentType.JSON)
            .body(invalidPayload)
        .when()
            .post("/api/login")
        .then()
            .statusCode(400)
            .contentType(ContentType.JSON)
            .body("error", equalTo("Missing password"));
    }

    @Test(priority = 5)
    @Story("User Management")
    @Description("Verify GET users with pagination")
    @Severity(SeverityLevel.NORMAL)
    public void testGetUsersWithPagination() {
        int page = 2;

        Response response = given()
            .queryParam("page", page)
        .when()
            .get("/api/users")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("page", equalTo(page))
            .body("per_page", notNullValue())
            .body("total", greaterThan(0))
            .body("total_pages", greaterThan(0))
            .body("data", notNullValue())
            .body("data.size()", greaterThan(0))
            .extract().response();

        // Validate pagination data
        int totalPages = response.jsonPath().getInt("total_pages");
        int currentPage = response.jsonPath().getInt("page");
        Assert.assertTrue(currentPage <= totalPages, "Current page should not exceed total pages");
    }

    @Test(priority = 6)
    @Story("User Management")
    @Description("Verify creating a new user")
    @Severity(SeverityLevel.NORMAL)
    public void testCreateUser() {
        String userPayload = "{\n" +
            "  \"name\": \"VeriQA Tester\",\n" +
            "  \"job\": \"QA Engineer\"\n" +
            "}";

        Response response = given()
            .contentType(ContentType.JSON)
            .body(userPayload)
        .when()
            .post("/api/users")
        .then()
            .statusCode(201)
            .contentType(ContentType.JSON)
            .body("name", equalTo("VeriQA Tester"))
            .body("job", equalTo("QA Engineer"))
            .body("id", notNullValue())
            .body("createdAt", notNullValue())
            .extract().response();

        // Validate creation timestamp format
        String createdAt = response.jsonPath().getString("createdAt");
        Assert.assertTrue(createdAt.matches("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}Z"), 
                         "Creation timestamp should be in ISO format");
    }

    @Test(priority = 7)
    @Story("User Management")
    @Description("Verify updating user information")
    @Severity(SeverityLevel.NORMAL)
    public void testUpdateUser() {
        int userId = 2;
        String updatePayload = "{\n" +
            "  \"name\": \"VeriQA Senior Tester\",\n" +
            "  \"job\": \"Senior QA Engineer\"\n" +
            "}";

        Response response = given()
            .contentType(ContentType.JSON)
            .pathParam("id", userId)
            .body(updatePayload)
        .when()
            .put("/api/users/{id}")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("name", equalTo("VeriQA Senior Tester"))
            .body("job", equalTo("Senior QA Engineer"))
            .body("updatedAt", notNullValue())
            .extract().response();

        // Validate update timestamp
        String updatedAt = response.jsonPath().getString("updatedAt");
        Assert.assertNotNull(updatedAt, "Update timestamp should be present");
    }

    @Test(priority = 8)
    @Story("User Management")
    @Description("Verify deleting a user")
    @Severity(SeverityLevel.NORMAL)
    public void testDeleteUser() {
        int userId = 2;

        given()
            .pathParam("id", userId)
        .when()
            .delete("/api/users/{id}")
        .then()
            .statusCode(204);
    }

    @Test(priority = 9)
    @Story("Data Validation")
    @Description("Verify single user response contains all required fields")
    @Severity(SeverityLevel.CRITICAL)
    public void testSingleUserDataStructure() {
        int userId = 2;

        given()
            .pathParam("id", userId)
        .when()
            .get("/api/users/{id}")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("data.id", equalTo(userId))
            .body("data.email", notNullValue())
            .body("data.first_name", notNullValue())
            .body("data.last_name", notNullValue())
            .body("data.avatar", notNullValue())
            .body("support.url", notNullValue())
            .body("support.text", notNullValue());
    }

    @Test(priority = 10)
    @Story("Error Handling")
    @Description("Verify 404 response for non-existent user")
    @Severity(SeverityLevel.NORMAL)
    public void testUserNotFound() {
        int nonExistentUserId = 23;

        given()
            .pathParam("id", nonExistentUserId)
        .when()
            .get("/api/users/{id}")
        .then()
            .statusCode(404);
    }
}
