package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@Component
public class ImageSizeModule implements Module {

    @Override
    public boolean supports(File file) {
        if (!file.isFile()) return false;
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg") ||
                name.endsWith(".png") || name.endsWith(".bmp") || name.endsWith(".gif");
    }

    @Override
    public String getDescription() {
        return "Вывод размера изображения";
    }

    @Override
    public void process(File file) {
        try {
            BufferedImage image = ImageIO.read(file);
            if (image != null) {
                System.out.println("Размер изображения: " + image.getWidth() + " x " + image.getHeight() + " пикселей");
                System.out.println("Всего пикселей: " + (image.getWidth() * image.getHeight()));
            } else {
                System.err.println("Не удалось прочитать изображение");
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении изображения: " + e.getMessage());
        }
    }
}