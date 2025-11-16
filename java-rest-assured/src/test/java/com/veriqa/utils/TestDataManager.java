package com.veriqa.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Test Data Manager for API Testing Framework
 * Handles test data loading and management
 */
public class TestDataManager {
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static Map<String, JsonNode> testDataCache = new HashMap<>();
    
    /**
     * Load test data from JSON file
     */
    public static JsonNode loadTestData(String fileName) {
        if (testDataCache.containsKey(fileName)) {
            return testDataCache.get(fileName);
        }
        
        try (InputStream inputStream = TestDataManager.class
                .getClassLoader().getResourceAsStream("testdata/" + fileName)) {
            
            if (inputStream == null) {
                throw new RuntimeException("Test data file not found: " + fileName);
            }
            
            JsonNode data = objectMapper.readTree(inputStream);
            testDataCache.put(fileName, data);
            return data;
            
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data: " + fileName, e);
        }
    }
    
    /**
     * Get user test data
     */
    public static JsonNode getUserData() {
        return loadTestData("users.json");
    }
    
    /**
     * Get API endpoints configuration
     */
    public static JsonNode getEndpoints() {
        return loadTestData("endpoints.json");
    }
    
    /**
     * Get test scenarios data
     */
    public static JsonNode getTestScenarios() {
        return loadTestData("scenarios.json");
    }
}
