package ru.sber.pract.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileInf {
    private String name;
    private boolean directory;
    private long size;
    private LocalDateTime date;
    private String sizeDisplay;
    private String dateDisplay;

    public FileInf(String name, boolean directory, long size, LocalDateTime date) {
        this.name = name;
        this.directory = directory;
        this.size = size;
        this.date = date;
        this.sizeDisplay = sizeFormat(size);
        this.dateDisplay = date.format(DATE_FORMATTER);
    }

    private DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    public String getName() {
        return name;
    }

    public boolean isDirectory() {
        return directory;
    }

    public long getSize() {
        return size;
    }

    public String getDateDisplay() {
        return dateDisplay;
    }

    public String getSizeDisplay() {
        return sizeDisplay;
    }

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
