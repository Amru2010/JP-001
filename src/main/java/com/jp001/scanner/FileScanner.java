package com.jp001.scanner;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.jp001.model.ApplicationFile;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;

public class FileScanner {
    private static final List<String> APP_EXTENSIONS = Arrays.asList("exe", "jar", "msi", "apk");

    public List<ApplicationFile> scanDirectories(List<String> directories) {
        List<ApplicationFile> result = new ArrayList<>();
        for (String dirPath : directories) {
            File dir = new File(dirPath);
            if (dir.exists() && dir.isDirectory()) {
                IOFileFilter fileFilter = new IOFileFilter() {
                    @Override
                    public boolean accept(File file) {
                        String ext = getExtension(file.getName());
                        return file.isFile() && APP_EXTENSIONS.contains(ext);
                    }
                    @Override
                    public boolean accept(File dir, String name) {
                        return true;
                    }
                };
                for (File file : FileUtils.listFiles(dir, fileFilter, TrueFileFilter.INSTANCE)) {
                    result.add(new ApplicationFile(file.getAbsolutePath(), file.getName()));
                }
            }
        }
        return result;
    }

    private String getExtension(String filename) {
        int dot = filename.lastIndexOf('.');
        return (dot == -1) ? "" : filename.substring(dot + 1).toLowerCase();
    }
} 