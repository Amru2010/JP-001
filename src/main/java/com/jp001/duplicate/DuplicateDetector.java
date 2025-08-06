package com.jp001.duplicate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.jp001.model.ApplicationFile;

public class DuplicateDetector {
    public Map<String, List<ApplicationFile>> findDuplicates(List<ApplicationFile> files) {
        Map<String, List<ApplicationFile>> hashToFiles = new HashMap<>();
        for (ApplicationFile file : files) {
            String hash = file.getHash();
            if (hash == null) continue;
            hashToFiles.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
        }
        // Only keep groups with more than one file (duplicates)
        Map<String, List<ApplicationFile>> duplicates = new HashMap<>();
        for (Map.Entry<String, List<ApplicationFile>> entry : hashToFiles.entrySet()) {
            if (entry.getValue().size() > 1) {
                duplicates.put(entry.getKey(), entry.getValue());
            }
        }
        return duplicates;
    }
} 