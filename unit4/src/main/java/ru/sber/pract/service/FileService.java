package ru.sber.pract.service;

import org.springframework.stereotype.Service;
import ru.sber.pract.dto.DirList;
import ru.sber.pract.dto.FileInf;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Сервисный класс для работы с файловой системой.
 */
@Service
public class FileService {

    /**
     * Получает список файлов и директорий по указанному пути.
     * Если путь не указан или пуст, используется домашняя директория пользователя.
     *
     * @param rawPath путь к директории
     * @return объект DirList, содержащий информацию о содержимом директории или сообщение об ошибке
     */
    public DirList getDirList(String rawPath) {
        String targetPath = rawPath;
        if (targetPath == null || targetPath.isBlank()) {
            targetPath = System.getProperty("user.home");
        }

        Path dir = Paths.get(targetPath).toAbsolutePath().normalize();
        Path parent = dir.getParent();
        String parentPath = (parent == null) ? null : parent.toString();

        if (!Files.isDirectory(dir) || !Files.isReadable(dir)) {
            return DirList.error(dir.toString(), parentPath, "Каталог недоступен для чтения: " + dir);
        }

        List<FileInf> files = new ArrayList<>();
        try (Stream<Path> stream = Files.list(dir)) {
            for (Path entry : (Iterable<Path>) stream::iterator) {
                boolean isDirectory = Files.isDirectory(entry);
                long size = isDirectory ? 0 : Files.size(entry);
                LocalDateTime date = LocalDateTime.ofInstant(Files.getLastModifiedTime(entry).toInstant(), ZoneId.systemDefault());

                files.add(new FileInf(entry.getFileName().toString(), isDirectory, size, date));
            }
        } catch (IOException e) {
            return DirList.error(dir.toString(), parentPath, "Ошибка чтения каталога: " + e.getMessage());
        }

        return DirList.success(dir.toString(), parentPath, files);
    }

}
