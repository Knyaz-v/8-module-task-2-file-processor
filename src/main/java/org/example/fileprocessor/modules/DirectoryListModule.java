package org.example.fileprocessor.modules;

import org.example.fileprocessor.Module;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class DirectoryListModule implements Module {

    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String getDescription() {
        return "Вывод списка файлов в каталоге";
    }

    @Override
    public void process(File file) {
        File[] files = file.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("Каталог пуст");
            return;
        }

        System.out.println("Содержимое каталога " + file.getAbsolutePath() + ":");
        System.out.println("Всего элементов: " + files.length);

        int fileCount = 0;
        int dirCount = 0;

        for (File f : files) {
            if (f.isFile()) {
                System.out.println("  📄 " + f.getName() + " (" + (f.length() / 1024) + " KB)");
                fileCount++;
            } else if (f.isDirectory()) {
                System.out.println("  📁 " + f.getName() + "/");
                dirCount++;
            }
        }

        System.out.println("\nИтого: " + fileCount + " файлов, " + dirCount + " подкаталогов");
    }
}