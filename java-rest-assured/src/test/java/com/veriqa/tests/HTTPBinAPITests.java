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
 * HTTPBin API Test Suite
 * Demonstrates reliable API testing scenarios using HTTPBin service
 * HTTPBin is a simple HTTP Request & Response service for testing
 */
@Epic("API Testing Framework")
@Feature("HTTPBin API Tests")
public class HTTPBinAPITests {

    @BeforeClass
    @Step("Setup HTTPBin API Base Configuration")
    public void setup() {
        RestAssured.baseURI = "https://httpbin.org";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test(priority = 1)
    @Story("HTTP Methods Testing")
    @Description("Verify GET request with query parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetWithQueryParams() {
        given()
            .queryParam("param1", "VeriQA")
            .queryParam("param2", "API Testing")
        .when()
            .get("/get")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("args.param1", equalTo("VeriQA"))
            .body("args.param2", equalTo("API Testing"))
            .body("url", containsString("httpbin.org/get"));
    }

    @Test(priority = 2)
    @Story("HTTP Methods Testing")
    @Description("Verify POST request with JSON body")
    @Severity(SeverityLevel.CRITICAL)
    public void testPostWithJsonBody() {
        String jsonPayload = "{\n" +
            "  \"name\": \"VeriQA Tester\",\n" +
            "  \"role\": \"QA Engineer\",\n" +
            "  \"company\": \"VeriQA Testing Solutions\"\n" +
            "}";

        Response response = given()
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post("/post")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("json.name", equalTo("VeriQA Tester"))
            .body("json.role", equalTo("QA Engineer"))
            .body("json.company", equalTo("VeriQA Testing Solutions"))
            .extract().response();

        // Additional validation
        String receivedName = response.jsonPath().getString("json.name");
        Assert.assertEquals(receivedName, "VeriQA Tester", "Name should match");
    }

    @Test(priority = 3)
    @Story("HTTP Methods Testing")
    @Description("Verify PUT request functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testPutRequest() {
        String putPayload = "{\n" +
            "  \"id\": 123,\n" +
            "  \"status\": \"updated\",\n" +
            "  \"timestamp\": \"2025-11-16\"\n" +
            "}";

        given()
            .contentType(ContentType.JSON)
            .body(putPayload)
        .when()
            .put("/put")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("json.id", equalTo(123))
            .body("json.status", equalTo("updated"))
            .body("json.timestamp", equalTo("2025-11-16"));
    }

    @Test(priority = 4)
    @Story("HTTP Methods Testing")
    @Description("Verify DELETE request functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testDeleteRequest() {
        given()
        .when()
            .delete("/delete")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("url", equalTo("https://httpbin.org/delete"));
    }

    @Test(priority = 5)
    @Story("HTTP Headers Testing")
    @Description("Verify custom headers are sent and received correctly")
    @Severity(SeverityLevel.CRITICAL)
    public void testCustomHeaders() {
        given()
            .header("X-Custom-Header", "VeriQA-Test-Value")
            .header("X-API-Version", "2.0")
            .header("X-Client", "REST-Assured")
        .when()
            .get("/headers")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("headers.X-Custom-Header", equalTo("VeriQA-Test-Value"))
            .body("headers.X-Api-Version", equalTo("2.0"))
            .body("headers.X-Client", equalTo("REST-Assured"));
    }

    @Test(priority = 6)
    @Story("Authentication Testing")
    @Description("Verify Basic Authentication")
    @Severity(SeverityLevel.CRITICAL)
    public void testBasicAuth() {
        String username = "veriqa";
        String password = "testing123";

        given()
            .auth().basic(username, password)
        .when()
            .get("/basic-auth/" + username + "/" + password)
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("authenticated", equalTo(true))
            .body("user", equalTo(username));
    }

    @Test(priority = 7)
    @Story("Authentication Testing")
    @Description("Verify Basic Authentication with wrong credentials")
    @Severity(SeverityLevel.NORMAL)
    public void testBasicAuthFailure() {
        given()
            .auth().basic("wrong", "credentials")
        .when()
            .get("/basic-auth/veriqa/testing123")
        .then()
            .statusCode(401);
    }

    @Test(priority = 8)
    @Story("Response Testing")
    @Description("Verify different HTTP status codes")
    @Severity(SeverityLevel.NORMAL)
    public void testStatusCodes() {
        // Test 200 OK
        given()
        .when()
            .get("/status/200")
        .then()
            .statusCode(200);

        // Test 404 Not Found
        given()
        .when()
            .get("/status/404")
        .then()
            .statusCode(404);

        // Test 500 Internal Server Error
        given()
        .when()
            .get("/status/500")
        .then()
            .statusCode(500);
    }

    @Test(priority = 9)
    @Story("Data Format Testing")
    @Description("Verify XML response handling")
    @Severity(SeverityLevel.NORMAL)
    public void testXMLResponse() {
        given()
        .when()
            .get("/xml")
        .then()
            .statusCode(200)
            .contentType("application/xml");
    }

    @Test(priority = 10)
    @Story("Performance Testing")
    @Description("Verify response delay functionality")
    @Severity(SeverityLevel.MINOR)
    public void testDelayedResponse() {
        int delaySeconds = 2;

        given()
        .when()
            .get("/delay/" + delaySeconds)
        .then()
            .statusCode(200)
            .time(greaterThan((long) delaySeconds * 1000)) // Should take at least 2 seconds
            .time(lessThan((long) delaySeconds * 1000 + 3000)); // But not more than 5 seconds
    }
}
