package com.poc.controller;

import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.poc.service.DemoService;

@RestController
@RequestMapping("/demo")
public class DemoController {
    
    private static final Logger logger = LoggerFactory.getLogger(DemoController.class);
    
    @Autowired
    private DemoService demoService;
    
    @GetMapping("/hello")
    public ResponseEntity<Map<String, String>> hello(@RequestParam(defaultValue = "World") String name) {
        String requestId = UUID.randomUUID().toString();
        
        MDC.put("requestId", requestId);
        MDC.put("endpoint", "/hello");
        MDC.put("method", "GET");
        
        logger.info("Received hello request for name: {}", name);
        
        try {
            Map<String, String> response = demoService.createGreeting(name);
            logger.info("Successfully processed hello request");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error processing hello request", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "Internal server error"));
        } finally {
            MDC.clear();
        }
    }
    
    @PostMapping("/process")
    public ResponseEntity<Map<String, Object>> processData(@RequestBody Map<String, Object> data) {
        String requestId = UUID.randomUUID().toString();
        
        MDC.put("requestId", requestId);
        MDC.put("endpoint", "/process");
        MDC.put("method", "POST");
        
        logger.info("Received process request with data keys: {}", data.keySet());
        
        try {
            Map<String, Object> result = demoService.processData(data);
            logger.info("Successfully processed data");
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("Error processing data: {}", data, e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", "Invalid data provided"));
        } finally {
            MDC.clear();
        }
    }
    
    @GetMapping("/simulate-error")
    public ResponseEntity<Map<String, String>> simulateError() {
        String requestId = UUID.randomUUID().toString();
        
        MDC.put("requestId", requestId);
        MDC.put("endpoint", "/simulate-error");
        MDC.put("method", "GET");
        
        logger.warn("Simulating error scenario");
        
        try {
            demoService.simulateError();
            return ResponseEntity.ok(Map.of("status", "success"));
        } catch (Exception e) {
            logger.error("Simulated error occurred", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", e.getMessage()));
        } finally {
            MDC.clear();
        }
    }
}