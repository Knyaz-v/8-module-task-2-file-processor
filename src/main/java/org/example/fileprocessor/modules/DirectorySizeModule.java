package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class DirectorySizeModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String getDescription() {
        return "Подсчет размера всех файлов в каталоге";
    }

    @Override
    public void process(File file) {
        long totalSize = calculateSize(file);
        int fileCount = countFiles(file);

        System.out.println("Размер каталога: " + formatSize(totalSize));
        System.out.println("Количество файлов: " + fileCount);
        System.out.println("Средний размер файла: " + formatSize(totalSize / Math.max(1, fileCount)));
    }

    private long calculateSize(File directory) {
        long size = 0;
        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    size += file.length();
                } else if (file.isDirectory()) {
                    size += calculateSize(file);
                }
            }
        }
        return size;
    }

    private int countFiles(File directory) {
        int count = 0;
        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    count++;
                } else if (file.isDirectory()) {
                    count += countFiles(file);
                }
            }
        }
        return count;
    }

    private String formatSize(long size) {
        if (size < 1024) return size + " B";
        if (size < 1024 * 1024) return String.format("%.2f KB", size / 1024.0);
        if (size < 1024 * 1024 * 1024) return String.format("%.2f MB", size / (1024.0 * 1024));
        return String.format("%.2f GB", size / (1024.0 * 1024 * 1024));
    }
}