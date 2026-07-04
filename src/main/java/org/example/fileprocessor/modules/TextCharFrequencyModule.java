package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class TextCharFrequencyModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".txt");
    }

    @Override
    public String getDescription() {
        return "Вывод частоты вхождения каждого символа";
    }

    @Override
    public void process(File file) {
        Map<Character, Integer> frequency = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int c;
            while ((c = reader.read()) != -1) {
                char character = (char) c;
                if (!Character.isWhitespace(character)) {
                    frequency.put(character, frequency.getOrDefault(character, 0) + 1);
                }
            }

            System.out.println("Частота вхождения символов:");
            frequency.entrySet().stream()
                    .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                    .forEach(entry ->
                            System.out.println("  '" + entry.getKey() + "': " + entry.getValue()));

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}