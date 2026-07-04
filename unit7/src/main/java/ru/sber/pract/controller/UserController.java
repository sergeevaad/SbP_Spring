package ru.sber.pract.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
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

    private boolean isAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    private User currentUser(Authentication auth) {
        return userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new IllegalStateException("Текущий пользователь не найден"));
    }

    @GetMapping("/")
    public String home(Authentication authentication) {
        User user = currentUser(authentication);
        if (isAdmin(authentication)) {
            return "redirect:/users";
        }
        return "redirect:/users/" + user.getId();
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAllByOrderByNameAsc());
        return "users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id); // книги удалятся каскадно
        return "redirect:/users";
    }

    @GetMapping("/users/{id}")
    public String editUserForm(@PathVariable Long id, Model model, Authentication authentication) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        User curUser = currentUser(authentication);
        boolean admin = isAdmin(authentication);

        model.addAttribute("user", user);
        model.addAttribute("books", bookRepository.findByUserId(id));
        model.addAttribute("newBook", new Book());
        model.addAttribute("readOnly", admin && !curUser.getId().equals(id));
        return "user-detail";
    }

    @PostMapping("/users/{id}")
    public String updateUser(@PathVariable Long id, @RequestParam String name, @RequestParam String email, Authentication authentication) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        user.setName(name);
        user.setEmail(email);
        userRepository.save(user);
        return "redirect:/users/" + id;
    }

    @PostMapping("/users/{id}/books")
    public String addBook(@PathVariable Long id, @RequestParam String title, @RequestParam String author, @RequestParam Integer year, Authentication authentication) {
        User curUser = currentUser(authentication);
        bookRepository.save(new Book(title, author, year, curUser));
        return "redirect:/users/" + id;
    }

    @PostMapping("/books/{bookId}/delete")
    public String deleteBook(@PathVariable Long bookId, @RequestParam Long userId) {
        bookRepository.deleteById(bookId);
        return "redirect:/users/" + userId;
    }

}
