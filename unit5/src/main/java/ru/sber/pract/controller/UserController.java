package ru.sber.pract.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.sber.pract.entity.Book;
import ru.sber.pract.entity.User;
import ru.sber.pract.repository.BookRepository;
import ru.sber.pract.repository.UserRepository;

@Controller
public class UserController {
    private UserRepository userRepository;
    private BookRepository bookRepository;

    @Autowired
    public UserController(UserRepository userRepository, BookRepository bookRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAllByOrderByNameAsc());
        model.addAttribute("newUser", new User());
        return "users";
    }

    @PostMapping("/users")
    public String createUser(@RequestParam String name, @RequestParam String email) {
        userRepository.save(new User(name, email));
        return "users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/users";
    }

    @GetMapping("/users/{id}")
    public String editUserForm(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        model.addAttribute("user", user);
        model.addAttribute("books", bookRepository.findByUserId(id));
        model.addAttribute("newBook", new Book());
        return "user-detail";
    }

    @PostMapping("/users/{id}")
    public String updateUser(@PathVariable Long id, @RequestParam String name, @RequestParam String email) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        user.setName(name);
        user.setEmail(email);
        userRepository.save(user);
        return "redirect:/users/" + id;
    }

    @PostMapping("/users/{id}/books")
    public String addBook(@PathVariable Long id, @RequestParam String title, @RequestParam String author,@RequestParam Integer year) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        bookRepository.save(new Book(title, author, year,user));
        return "redirect:/users/" + id;
    }

    @PostMapping("/books/{bookId}/delete")
    public String deleteBook(@PathVariable Long bookId, @RequestParam Long userId) {
        bookRepository.deleteById(bookId);
        return "redirect:/users/" + userId;
    }

}
