package com.jp001.config;

import java.io.File;
import java.util.Collections;
import java.util.List;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.jp001.model.CategoryRule;

public class ConfigManager {
    private static final String CONFIG_PATH = "src/main/resources/config.json";
    private static final String RULES_PATH = "src/main/resources/rules.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<String> loadScanDirectories() {
        try {
            JsonNode root = objectMapper.readTree(new File(CONFIG_PATH));
            return objectMapper.convertValue(root.get("scanDirectories"), new TypeReference<List<String>>(){});
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<CategoryRule> loadCategoryRules() {
        try {
            return objectMapper.readValue(new File(RULES_PATH), new TypeReference<List<CategoryRule>>(){});
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
} 