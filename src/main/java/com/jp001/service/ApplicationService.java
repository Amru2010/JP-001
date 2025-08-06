package com.jp001.service;

import org.springframework.stereotype.Service;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import com.jp001.model.ApplicationFile;
import com.jp001.model.CategoryRule;
import com.jp001.config.ConfigManager;
import com.jp001.scanner.FileScanner;
import com.jp001.hash.HashGenerator;
import com.jp001.duplicate.DuplicateDetector;
import com.jp001.categorizer.Categorizer;

@Service
public class ApplicationService {
    private final ConfigManager configManager = new ConfigManager();
    private final FileScanner fileScanner = new FileScanner();
    private final HashGenerator hashGenerator = new HashGenerator();
    private final DuplicateDetector duplicateDetector = new DuplicateDetector();
    private final Categorizer categorizer = new Categorizer();

    // In-memory storage for last scan
    private List<ApplicationFile> scannedFiles = new ArrayList<>();
    private Map<String, List<ApplicationFile>> duplicateGroups = Collections.emptyMap();
    private Map<String, List<ApplicationFile>> categories = Collections.emptyMap();

    public String scanApplications() {
        List<String> directories = configManager.loadScanDirectories();
        List<CategoryRule> rules = configManager.loadCategoryRules();
        scannedFiles = fileScanner.scanDirectories(directories);
        // Hash each file
        for (ApplicationFile appFile : scannedFiles) {
            String hash = hashGenerator.generateSHA256(new File(appFile.getPath()));
            appFile.setHash(hash);
        }
        // Detect duplicates
        duplicateGroups = duplicateDetector.findDuplicates(scannedFiles);
        // Categorize
        categories = categorizer.categorize(scannedFiles, rules);
        return String.format("Scan complete. Files scanned: %d, Duplicates found: %d, Categories: %d", scannedFiles.size(), duplicateGroups.size(), categories.size());
    }

    public List<List<ApplicationFile>> getDuplicateGroups() {
        return new ArrayList<>(duplicateGroups.values());
    }

    public Map<String, List<ApplicationFile>> getCategories() {
        return categories;
    }

    public void deleteFiles(List<String> paths) {
        for (String path : paths) {
            try {
                File file = new File(path);
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        // After deletion, re-scan to update state
        scanApplications();
    }
} 