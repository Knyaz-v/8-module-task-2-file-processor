package org.example.fileprocessor.modules;

import com.drew.imaging.ImageMetadataReader;
import com.drew.imaging.ImageProcessingException;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

@Component
public class ImageExifModule implements Module {

    @Override
    public boolean supports(File file) {
        if (!file.isFile()) return false;
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg");
    }

    @Override
    public String getDescription() {
        return "Вывод информации EXIF из изображения";
    }

    @Override
    public void process(File file) {
        try {
            Metadata metadata = ImageMetadataReader.readMetadata(file);

            System.out.println("Информация EXIF:");
            for (Directory directory : metadata.getDirectories()) {
                for (Tag tag : directory.getTags()) {
                    System.out.println("  " + tag.getTagName() + ": " + tag.getDescription());
                }
                if (directory.hasErrors()) {
                    for (String error : directory.getErrors()) {
                        System.err.println("ERROR: " + error);
                    }
                }
            }
        } catch (ImageProcessingException | IOException e) {
            System.err.println("Ошибка при чтении EXIF: " + e.getMessage());
        }
    }
}