package com.jp001.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Map;
import com.jp001.model.ApplicationFile;
import com.jp001.service.ApplicationService;

@RestController
@RequestMapping("/api")
public class ApplicationController {
    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/scan")
    public ResponseEntity<String> scanApplications() {
        String result = applicationService.scanApplications();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/duplicates")
    public ResponseEntity<List<List<ApplicationFile>>> getDuplicates() {
        List<List<ApplicationFile>> duplicates = applicationService.getDuplicateGroups();
        return ResponseEntity.ok(duplicates);
    }

    @PostMapping("/duplicates/delete")
    public ResponseEntity<String> deleteDuplicates(@RequestBody List<String> filePaths) {
        applicationService.deleteFiles(filePaths);
        return ResponseEntity.ok("Delete request processed");
    }

    @GetMapping("/categories")
    public ResponseEntity<Map<String, List<ApplicationFile>>> getCategories() {
        Map<String, List<ApplicationFile>> categories = applicationService.getCategories();
        return ResponseEntity.ok(categories);
    }
} 