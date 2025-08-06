package com.jp001.model;

import java.util.List;

public class CategoryRule {
    private String category;
    private Match match;

    public static class Match {
        private List<String> pathContains;
        private String nameRegex;

        public Match() {}
        public Match(List<String> pathContains, String nameRegex) {
            this.pathContains = pathContains;
            this.nameRegex = nameRegex;
        }
        public List<String> getPathContains() { return pathContains; }
        public void setPathContains(List<String> pathContains) { this.pathContains = pathContains; }
        public String getNameRegex() { return nameRegex; }
        public void setNameRegex(String nameRegex) { this.nameRegex = nameRegex; }
    }

    public CategoryRule() {}
    public CategoryRule(String category, Match match) {
        this.category = category;
        this.match = match;
    }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Match getMatch() { return match; }
    public void setMatch(Match match) { this.match = match; }
} 