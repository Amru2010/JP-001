package com.jp001.categorizer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.jp001.model.ApplicationFile;
import com.jp001.model.CategoryRule;

public class Categorizer {
    public Map<String, List<ApplicationFile>> categorize(List<ApplicationFile> files, List<CategoryRule> rules) {
        Map<String, List<ApplicationFile>> categoryMap = new HashMap<>();
        for (ApplicationFile file : files) {
            String assignedCategory = "Uncategorized";
            for (CategoryRule rule : rules) {
                if (matches(file, rule)) {
                    assignedCategory = rule.getCategory();
                    break;
                }
            }
            file.setCategory(assignedCategory);
            categoryMap.computeIfAbsent(assignedCategory, k -> new ArrayList<>()).add(file);
        }
        return categoryMap;
    }

    private boolean matches(ApplicationFile file, CategoryRule rule) {
        CategoryRule.Match match = rule.getMatch();
        boolean pathMatch = false;
        if (match.getPathContains() != null) {
            for (String keyword : match.getPathContains()) {
                if (file.getPath().toLowerCase().contains(keyword.toLowerCase())) {
                    pathMatch = true;
                    break;
                }
            }
        }
        boolean nameMatch = false;
        if (match.getNameRegex() != null) {
            nameMatch = file.getName().toLowerCase().matches(match.getNameRegex().toLowerCase());
        }
        return pathMatch || nameMatch;
    }
} 