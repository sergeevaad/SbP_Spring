package ru.sber.pract.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.sber.pract.dto.DirList;
import ru.sber.pract.service.FileService;

@Controller
public class FileController {
    private FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @GetMapping("/files")
    public String listDirectory(@RequestParam(required = false) String path, Model model) {
        DirList listing = fileService.getDirList(path);

        model.addAttribute("listing", listing);
        return "file-list";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/files";
    }

}
