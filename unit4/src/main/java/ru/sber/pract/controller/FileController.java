package ru.sber.pract.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.sber.pract.dto.DirList;
import ru.sber.pract.service.FileService;

/**
 * Контроллер для управления файловой системой.
 */
@Controller
public class FileController {
    private FileService fileService;

    /**
     * Конструктор контроллера
     * @param fileService сервис для работы с файловой системой
     */
    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    /**
     * Обрабатывает GET-запросы по пути "/files" для отображения содержимого директории.
     *
     * @param path путь к директории
     * @param model модель для передачи данных в представление
     * @return имя представления "file-list" для отображения списка файлов
     */
    @GetMapping("/files")
    public String listDirectory(@RequestParam(required = false) String path, Model model) {
        DirList listing = fileService.getDirList(path);

        model.addAttribute("listing", listing);
        return "file-list";
    }

    /**
     * Обрабатывает корневой GET-запрос.
     * Перенаправляет пользователя на страницу со списком файлов.
     *
     * @return строка перенаправления на "/files"
     */
    @GetMapping("/")
    public String index() {
        return "redirect:/files";
    }

}
