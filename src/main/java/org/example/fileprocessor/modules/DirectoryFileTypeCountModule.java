package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@Component
public class DirectoryFileTypeCountModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String getDescription() {
        return "Подсчет количества файлов по типам расширений";
    }

    @Override
    public void process(File file) {
        Map<String, Integer> extensionCount = new HashMap<>();
        analyzeDirectory(file, extensionCount);

        System.out.println("Статистика по типам файлов:");
        extensionCount.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(entry -> {
                    String ext = entry.getKey().isEmpty() ? "Без расширения" : entry.getKey();
                    System.out.println("  " + ext + ": " + entry.getValue() + " файлов");
                });
    }

    private void analyzeDirectory(File directory, Map<String, Integer> extensionCount) {
        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    String extension = getFileExtension(file);
                    extensionCount.put(extension, extensionCount.getOrDefault(extension, 0) + 1);
                } else if (file.isDirectory()) {
                    analyzeDirectory(file, extensionCount);
                }
            }
        }
    }

    private String getFileExtension(File file) {
        String name = file.getName();
        int lastDot = name.lastIndexOf('.');
        if (lastDot > 0 && lastDot < name.length() - 1) {
            return name.substring(lastDot + 1).toLowerCase();
        }
        return "";
    }
}