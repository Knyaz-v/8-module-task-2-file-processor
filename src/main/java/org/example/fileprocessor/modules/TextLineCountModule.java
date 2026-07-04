package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

@Component
public class TextLineCountModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".txt");
    }

    @Override
    public String getDescription() {
        return "Подсчет количества строк в текстовом файле";
    }

    @Override
    public void process(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            long lines = reader.lines().count();
            System.out.println("Количество строк: " + lines);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}