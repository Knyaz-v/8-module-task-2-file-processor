package org.example.fileprocessor;

import org.example.fileprocessor.service.ModuleService;
import org.springframework.boot.Banner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class FileProcessorApplication implements CommandLineRunner {

    private final ModuleService moduleService;

    public FileProcessorApplication(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(FileProcessorApplication.class);
        app.setBannerMode(Banner.Mode.OFF);
        app.run(args);
    }

    @Override
    public void run(String... args) {
        if (args.length == 0) {
            System.err.println("Ошибка: Укажите имя файла как аргумент командной строки");
            System.exit(1);
        }

        String fileName = args[0];
        File file = new File(fileName);

        if (!file.exists()) {
            System.err.println("Ошибка: Файл не существует: " + fileName);
            System.exit(1);
        }

        List<Module> supportedModules = moduleService.findSupportedModules(file);

        if (supportedModules.isEmpty()) {
            System.err.println("Нет модулей, поддерживающих формат файла: " + fileName);
            System.exit(1);
        }

        System.out.println("\n=== Файл: " + file.getName() + " ===");
        System.out.println("Доступные функции:");

        for (int i = 0; i < supportedModules.size(); i++) {
            System.out.println((i + 1) + ". " + supportedModules.get(i).getDescription());
        }

        System.out.print("\nВыберите номер функции (1-" + supportedModules.size() + "): ");

        int choice = 0;

        try (Scanner scanner = new Scanner(System.in)) {
            choice = Integer.parseInt(scanner.nextLine());
            if (choice < 1 || choice > supportedModules.size()) {
                System.err.println("Неверный выбор");
                System.exit(1);
            }
        } catch (NumberFormatException e) {
            System.err.println("Неверный формат ввода");
            System.exit(1);
        }

        System.out.println("\n--- Выполнение: " +
                supportedModules.get(choice - 1).getDescription() + " ---");
        supportedModules.get(choice - 1).process(file);

        System.exit(0);
    }
}