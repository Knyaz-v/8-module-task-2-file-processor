package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@Component
public class ImageAverageColorModule implements Module {

    @Override
    public boolean supports(File file) {
        if (!file.isFile()) return false;
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg") ||
                name.endsWith(".png") || name.endsWith(".bmp");
    }

    @Override
    public String getDescription() {
        return "Определение среднего цвета изображения";
    }

    @Override
    public void process(File file) {
        try {
            BufferedImage image = ImageIO.read(file);
            if (image != null) {
                long sumRed = 0, sumGreen = 0, sumBlue = 0;
                int pixelCount = image.getWidth() * image.getHeight();

                for (int x = 0; x < image.getWidth(); x++) {
                    for (int y = 0; y < image.getHeight(); y++) {
                        Color color = new Color(image.getRGB(x, y));
                        sumRed += color.getRed();
                        sumGreen += color.getGreen();
                        sumBlue += color.getBlue();
                    }
                }

                int avgRed = (int) (sumRed / pixelCount);
                int avgGreen = (int) (sumGreen / pixelCount);
                int avgBlue = (int) (sumBlue / pixelCount);

                System.out.println("Средний цвет RGB: (" + avgRed + ", " + avgGreen + ", " + avgBlue + ")");
                System.out.println("HEX: #" + String.format("%02x%02x%02x", avgRed, avgGreen, avgBlue));

                // Определение доминирующего тона
                if (avgRed > avgGreen && avgRed > avgBlue) {
                    System.out.println("Доминирующий тон: Красный");
                } else if (avgGreen > avgRed && avgGreen > avgBlue) {
                    System.out.println("Доминирующий тон: Зеленый");
                } else if (avgBlue > avgRed && avgBlue > avgGreen) {
                    System.out.println("Доминирующий тон: Синий");
                } else {
                    System.out.println("Доминирующий тон: Нейтральный");
                }
            } else {
                System.err.println("Не удалось прочитать изображение");
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении изображения: " + e.getMessage());
        }
    }
}