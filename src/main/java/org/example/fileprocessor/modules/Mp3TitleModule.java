package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import com.mpatric.mp3agic.ID3v1;
import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.Mp3File;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class Mp3TitleModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String getDescription() {
        return "Вывод названия трека из тегов MP3";
    }

    @Override
    public void process(File file) {
        try {
            Mp3File mp3file = new Mp3File(file.getAbsolutePath());

            System.out.println("Информация о треке:");
            if (mp3file.hasId3v2Tag()) {
                ID3v2 id3v2Tag = mp3file.getId3v2Tag();
                printTagInfo(id3v2Tag.getTitle(), id3v2Tag.getArtist(),
                        id3v2Tag.getAlbum(), id3v2Tag.getYear());
            } else if (mp3file.hasId3v1Tag()) {
                ID3v1 id3v1Tag = mp3file.getId3v1Tag();
                printTagInfo(id3v1Tag.getTitle(), id3v1Tag.getArtist(),
                        id3v1Tag.getAlbum(), id3v1Tag.getYear());
            } else {
                System.out.println("  Теги ID3 не найдены");
                System.out.println("  Имя файла: " + file.getName());
            }
        } catch (Exception e) {
            System.err.println("Ошибка при чтении MP3: " + e.getMessage());
        }
    }

    private void printTagInfo(String title, String artist, String album, String year) {
        System.out.println("  Название: " + (title != null ? title : "Не указано"));
        System.out.println("  Исполнитель: " + (artist != null ? artist : "Не указан"));
        System.out.println("  Альбом: " + (album != null ? album : "Не указан"));
        System.out.println("  Год: " + (year != null ? year : "Не указан"));
    }
}