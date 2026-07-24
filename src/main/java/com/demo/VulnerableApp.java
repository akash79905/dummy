package com.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class VulnerableApp {
    private static final Logger logger = LogManager.getLogger(VulnerableApp.class);
    
    public static void main(String[] args) throws Exception {
        // Using vulnerable Jackson API
        ObjectMapper mapper = new ObjectMapper();
        mapper.enableDefaultTyping(); // This is vulnerable!
        
        String json = "{\"name\":\"test\"}";
        Object obj = mapper.readValue(json, Object.class);
        
        // Using vulnerable Log4j
        logger.info("Processing: {}", obj);
        
        System.out.println("App running with vulnerable dependencies!");
    }
}