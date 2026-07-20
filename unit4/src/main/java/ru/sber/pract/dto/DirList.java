package ru.sber.pract.dto;

import java.util.Collections;
import java.util.List;

/**
 * DTO для передачи информации о содержимом директории.
 */
public class DirList {
    private String curPath;
    private String parentPath;
    private List<FileInf> files;
    private String errMessage;

    /**
     * Конструктор для создания объекта DirList.
     * Используется фабричными методами.
     *
     * @param curPath текущий путь к директории
     * @param parentPath путь к родительской директории
     * @param files список файлов в директории
     * @param errMessage сообщение об ошибке
     */
    private DirList (String curPath, String parentPath, List<FileInf> files, String errMessage){
        this.curPath = curPath;
        this.parentPath = parentPath;
        this.files = files;
        this.errMessage = errMessage;
    }

    /**
     * Создает объект DirList для успешного результата.
     *
     * @param currentPath текущий путь к директории
     * @param parentPath путь к родительской директории
     * @param files список файлов в директории
     * @return объект DirList без ошибок
     */
    public static DirList success(String currentPath, String parentPath, List<FileInf> files) {
        return new DirList(currentPath, parentPath, files, null);
    }

    /**
     * Создает объект DirList для ошибочного результата.
     *
     * @param currentPath текущий путь к директории
     * @param parentPath путь к родительской директории
     * @param errMessage сообщение об ошибке
     * @return объект DirList с пустым списком файлов и сообщением об ошибке
     */
    public static DirList error(String currentPath, String parentPath, String errMessage) {
        return new DirList(currentPath, parentPath, Collections.emptyList(), errMessage);
    }

    /**
     * Возвращает текущий путь к директории.
     *
     * @return строковое представление текущего пути
     */
    public String getCurPath() {
        return curPath;
    }

    /**
     * Возвращает путь к родительской директории.
     *
     * @return путь к родительской директории или null, если родителя нет
     */
    public String getParentPath() {
        return parentPath;
    }

    /**
     * Возвращает список файлов и директорий.
     *
     * @return список объектов FileInf
     */
    public List<FileInf> getFiles() {
        return files;
    }

    /**
     * Возвращает сообщение об ошибке.
     *
     * @return сообщение об ошибке или null, если ошибки нет
     */
    public String getErrorMessage() {
        return errMessage;
    }

    /**
     * Проверяет наличие ошибки.
     *
     * @return true, если есть сообщение об ошибке, иначе false
     */
    public boolean hasError() {
        return errMessage != null;
    }

    /**
     * Проверяет наличие родительской директории.
     *
     * @return true, если родительская директория существует, иначе false
     */
    public boolean hasParent() {
        return parentPath != null;
    }
}
