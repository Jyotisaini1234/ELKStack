package com.poc.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);
    private final Random random = new Random();
    
    public Map<String, String> createGreeting(String name) {
        MDC.put("operation", "createGreeting");
        MDC.put("userName", name);
        
        logger.debug("Creating greeting for user: {}", name);
        
        // Simulate processing time
        try {
            TimeUnit.MILLISECONDS.sleep(random.nextInt(100));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Thread interrupted during greeting creation");
        }
        
        Map<String, String> greeting = new HashMap<>();
        greeting.put("message", "Hello, " + name + "!");
        greeting.put("timestamp", LocalDateTime.now().toString());
        greeting.put("service", "DemoService");
        
        logger.info("Created greeting for user: {}", name);
        return greeting;
    }
    
    public Map<String, Object> processData(Map<String, Object> inputData) {
        MDC.put("operation", "processData");
        MDC.put("dataSize", String.valueOf(inputData.size()));
        
        logger.debug("Processing data with {} fields", inputData.size());
        
        if (inputData.isEmpty()) {
            logger.warn("Received empty data for processing");
            throw new IllegalArgumentException("Input data cannot be empty");
        }
        
        // Simulate data processing
        try {
            TimeUnit.MILLISECONDS.sleep(random.nextInt(200));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Thread interrupted during data processing");
        }
        
        Map<String, Object> result = new HashMap<>(inputData);
        result.put("processed", true);
        result.put("processedAt", LocalDateTime.now().toString());
        result.put("processingTime", random.nextInt(200) + "ms");
        
        logger.info("Successfully processed data with {} fields", inputData.size());
        return result;
    }
    
    public void simulateError() {
        MDC.put("operation", "simulateError");
        
        logger.debug("Simulating various error scenarios");
        
        int errorType = random.nextInt(4);
        
        switch (errorType) {
            case 0:
                logger.error("Simulating database connection error");
                throw new RuntimeException("Database connection failed");
            case 1:
                logger.error("Simulating validation error");
                throw new IllegalArgumentException("Invalid input parameters");
            case 2:
                logger.error("Simulating external service timeout");
                throw new RuntimeException("External service timeout after 30 seconds");
            case 3:
                logger.error("Simulating out of memory error");
                throw new OutOfMemoryError("Heap space exhausted");
            default:
                logger.info("No error simulated this time");
        }
    }
}