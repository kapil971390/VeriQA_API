package com.veriqa.utils;

import io.restassured.response.Response;
import org.testng.Assert;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Advanced API Response Validator
 * Provides enhanced validation methods for API responses
 */
public class ResponseValidator {
    
    private static final int DEFAULT_MAX_RESPONSE_TIME = 5000; // 5 seconds
    
    /**
     * Validate response time is within acceptable limits
     */
    public static void validateResponseTime(Response response, int maxTimeMs) {
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime <= maxTimeMs, 
            String.format("Response time %dms exceeded maximum %dms", responseTime, maxTimeMs));
    }
    
    public static void validateResponseTime(Response response) {
        validateResponseTime(response, DEFAULT_MAX_RESPONSE_TIME);
    }
    
    /**
     * Validate JSON structure and required fields
     */
    public static void validateRequiredFields(Response response, String... requiredFields) {
        for (String field : requiredFields) {
            Object fieldValue = response.jsonPath().get(field);
            Assert.assertNotNull(fieldValue, "Required field '" + field + "' is missing");
        }
    }
    
    /**
     * Validate array response has minimum elements
     */
    public static void validateArraySize(Response response, String arrayPath, int minSize) {
        List<Object> array = response.jsonPath().getList(arrayPath);
        Assert.assertTrue(array.size() >= minSize, 
            String.format("Array '%s' has %d elements, expected at least %d", 
                arrayPath, array.size(), minSize));
    }
    
    /**
     * Validate timestamp format (ISO 8601)
     */
    public static void validateTimestamp(Response response, String timestampField) {
        String timestamp = response.jsonPath().getString(timestampField);
        Assert.assertNotNull(timestamp, "Timestamp field '" + timestampField + "' is null");
        
        try {
            LocalDateTime.parse(timestamp, DateTimeFormatter.ISO_DATE_TIME);
        } catch (Exception e) {
            Assert.fail("Invalid timestamp format for field '" + timestampField + "': " + timestamp);
        }
    }
    
    /**
     * Validate email format
     */
    public static void validateEmailFormat(Response response, String emailField) {
        String email = response.jsonPath().getString(emailField);
        Assert.assertNotNull(email, "Email field '" + emailField + "' is null");
        Assert.assertTrue(email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"),
            "Invalid email format: " + email);
    }
    
    /**
     * Validate ID field is positive integer
     */
    public static void validateIdField(Response response, String idField) {
        Integer id = response.jsonPath().getInt(idField);
        Assert.assertNotNull(id, "ID field '" + idField + "' is null");
        Assert.assertTrue(id > 0, "ID field '" + idField + "' must be positive, got: " + id);
    }
    
    /**
     * Validate pagination response
     */
    public static void validatePagination(Response response) {
        validateRequiredFields(response, "page", "per_page", "total", "total_pages");
        
        int page = response.jsonPath().getInt("page");
        int totalPages = response.jsonPath().getInt("total_pages");
        int total = response.jsonPath().getInt("total");
        int perPage = response.jsonPath().getInt("per_page");
        
        Assert.assertTrue(page > 0, "Page number must be positive");
        Assert.assertTrue(totalPages > 0, "Total pages must be positive");
        Assert.assertTrue(total >= 0, "Total count cannot be negative");
        Assert.assertTrue(perPage > 0, "Per page count must be positive");
        Assert.assertTrue(page <= totalPages, "Current page cannot exceed total pages");
    }
}
