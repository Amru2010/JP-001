package com.jp001.model;

public class ApplicationFile {
    private String path;
    private String name;
    private String hash;
    private String category;

    public ApplicationFile() {}
    public ApplicationFile(String path, String name) {
        this.path = path;
        this.name = name;
    }
    public ApplicationFile(String path, String name, String hash, String category) {
        this.path = path;
        this.name = name;
        this.hash = hash;
        this.category = category;
    }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getHash() { return hash; }
    public void setHash(String hash) { this.hash = hash; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
} 