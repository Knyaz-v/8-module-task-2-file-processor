package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
public class TextWordCountModule implements Module {

    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "и", "в", "на", "с", "по", "к", "у", "за", "из", "о", "об", "от", "для",
            "а", "но", "или", "и", "что", "это", "как", "так", "все", "было", "при"
    ));

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".txt");
    }

    @Override
    public String getDescription() {
        return "Подсчет количества уникальных слов (исключая стоп-слова)";
    }

    @Override
    public void process(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            Set<String> uniqueWords = new HashSet<>();
            String line;
            int totalWords = 0;

            while ((line = reader.readLine()) != null) {
                String[] words = line.toLowerCase().split("[^а-яА-Яa-zA-Z]+");
                for (String word : words) {
                    if (word.length() > 0 && !STOP_WORDS.contains(word)) {
                        uniqueWords.add(word);
                        totalWords++;
                    }
                }
            }

            System.out.println("Всего значимых слов: " + totalWords);
            System.out.println("Уникальных значимых слов: " + uniqueWords.size());
            System.out.println("Лексическое разнообразие: " +
                    String.format("%.2f", (double) uniqueWords.size() / totalWords * 100) + "%");

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}