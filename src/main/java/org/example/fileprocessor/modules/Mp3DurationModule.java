package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import com.mpatric.mp3agic.Mp3File;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class Mp3DurationModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String getDescription() {
        return "Вывод длительности MP3 в секундах";
    }

    @Override
    public void process(File file) {
        try {
            Mp3File mp3file = new Mp3File(file.getAbsolutePath());
            long duration = mp3file.getLengthInSeconds();

            System.out.println("Длительность: " + duration + " секунд");

            long hours = duration / 3600;
            long minutes = (duration % 3600) / 60;
            long seconds = duration % 60;

            if (hours > 0) {
                System.out.println("Форматированно: " + hours + "ч " + minutes + "м " + seconds + "с");
            } else if (minutes > 0) {
                System.out.println("Форматированно: " + minutes + "м " + seconds + "с");
            } else {
                System.out.println("Форматированно: " + seconds + "с");
            }
        } catch (Exception e) {
            System.err.println("Ошибка при чтении MP3: " + e.getMessage());
        }
    }
}