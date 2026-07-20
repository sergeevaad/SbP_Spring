package ru.sber.pract.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * DTO для представления информации о файле или директории.
 */
public class FileInf {
    private String name;
    private boolean directory;
    private long size;
    private LocalDateTime date;
    private String sizeDisplay;
    private String dateDisplay;

    /**
     * Конструктор для создания объекта информации о файле/директории.
     * Автоматически форматирует размер и дату для отображения.
     *
     * @param name имя файла или директории
     * @param directory true, если это директория, false если файл
     * @param size размер файла в байтах (для директорий передается 0)
     * @param date дата и время последнего изменения
     */
    public FileInf(String name, boolean directory, long size, LocalDateTime date) {
        this.name = name;
        this.directory = directory;
        this.size = size;
        this.date = date;
        this.sizeDisplay = sizeFormat(size);
        this.dateDisplay = date.format(DATE_FORMATTER);
    }

    private DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    /**
     * Возвращает имя файла или директории.
     *
     * @return имя объекта в файловой системе
     */
    public String getName() {
        return name;
    }

    /**
     * Проверяет, является ли объект директорией.
     *
     * @return true, если это директория, false если файл
     */
    public boolean isDirectory() {
        return directory;
    }

    /**
     * Возвращает размер файла в байтах.
     *
     * @return размер в байтах (для директорий всегда 0)
     */
    public long getSize() {
        return size;
    }

    /**
     * Возвращает отформатированную дату последнего изменения.
     *
     * @return строковое представление даты
     */
    public String getDateDisplay() {
        return dateDisplay;
    }

    /**
     * Возвращает отформатированный размер файла.
     *
     * @return строковое представление размера с единицами измерения
     */
    public String getSizeDisplay() {
        return sizeDisplay;
    }

    /**
     * Форматирует размер файла из байтов в удобный для чтения формат.
     *
     * @param bytes размер в байтах
     * @return отформатированная строка с единицами измерения.
     */
    private String sizeFormat(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        String[] units = {"KB", "MB", "GB", "TB"};
        double val = bytes;
        int i = -1;
        do {
            val /= 1024;
            i++;
        } while (val >= 1024 && i < units.length - 1);

        return "%.2f %s".formatted(val, units[i]);
    }
}
