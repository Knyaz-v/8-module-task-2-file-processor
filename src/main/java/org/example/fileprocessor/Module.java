package org.example.fileprocessor;

import java.io.File;

public interface Module {
    //Проверяет, поддерживает ли модуль данный файл
    boolean supports(File file);

    //Возвращает описание функции модуля
    String getDescription();

    //Выполняет основную функцию модуля
    void process(File file);
}