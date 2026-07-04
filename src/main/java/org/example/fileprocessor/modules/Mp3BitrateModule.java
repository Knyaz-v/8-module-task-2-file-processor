package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import com.mpatric.mp3agic.Mp3File;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class Mp3BitrateModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String getDescription() {
        return "Анализ битрейта и частоты дискретизации MP3";
    }

    @Override
    public void process(File file) {
        try {
            Mp3File mp3file = new Mp3File(file.getAbsolutePath());

            System.out.println("Техническая информация MP3:");
            System.out.println("  Битрейт: " + mp3file.getBitrate() + " kbps");
            System.out.println("  Частота дискретизации: " + mp3file.getSampleRate() + " Hz");
            System.out.println("  Размер файла: " + (mp3file.getLength() / 1024) + " KB");

            // Качество звука
            int bitrate = mp3file.getBitrate();
            if (bitrate >= 320) {
                System.out.println("  Качество: Отличное (320+ kbps)");
            } else if (bitrate >= 256) {
                System.out.println("  Качество: Хорошее (256-319 kbps)");
            } else if (bitrate >= 192) {
                System.out.println("  Качество: Среднее (192-255 kbps)");
            } else {
                System.out.println("  Качество: Низкое (<192 kbps)");
            }

            // Рекомендация по сжатию
            if (mp3file.getLengthInSeconds() > 0) {
                long fileSizeKB = mp3file.getLength() / 1024;
                double sizePerSecond = (double) fileSizeKB / mp3file.getLengthInSeconds();
                if (sizePerSecond > 40) {
                    System.out.println("  Рекомендация: Файл можно сжать для экономии места");
                }
            }
        } catch (Exception e) {
            System.err.println("Ошибка при чтении MP3: " + e.getMessage());
        }
    }
}