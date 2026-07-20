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

/**
 * Контроллер для управления пользователями и их книгами.
 */
@Controller
public class UserController {
    private UserRepository userRepository;
    private BookRepository bookRepository;

    /**
     * Конструктор контроллера с внедрением зависимостей репозиториев.
     *
     * @param userRepository репозиторий для работы с сущностями User
     * @param bookRepository репозиторий для работы с сущностями Book
     */
    @Autowired
    public UserController(UserRepository userRepository, BookRepository bookRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    /**
     * Отображает список всех пользователей.
     * Пользователи сортируются по имени в алфавитном порядке.
     *
     * @param model модель Spring для передачи данных в представление
     * @return имя представления "users" для отображения списка пользователей
     */
    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAllByOrderByNameAsc());
        model.addAttribute("newUser", new User());
        return "users";
    }

    /**
     * Создает нового пользователя.
     *
     * @param name имя пользователя (обязательный параметр)
     * @param email электронная почта пользователя (обязательный параметр, должна быть уникальной)
     * @return перенаправление на страницу со списком пользователей
     */
    @PostMapping("/users")
    public String createUser(@RequestParam String name, @RequestParam String email) {
        userRepository.save(new User(name, email));
        return "users";
    }

    /**
     * Удаляет пользователя по его идентификатору.
     * При удалении пользователя также удаляются все его книги благодаря каскадному удалению.
     *
     * @param id идентификатор пользователя для удаления
     * @return перенаправление на страницу со списком пользователей
     */
    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/users";
    }

    /**
     * Отображает форму редактирования пользователя.
     * Показывает информацию о пользователе и список его книг.
     *
     * @param id идентификатор пользователя
     * @param model модель Spring для передачи данных в представление
     * @return имя представления "user-detail" для отображения деталей пользователя
     * @throws IllegalArgumentException если пользователь с указанным ID не найден
     */
    @GetMapping("/users/{id}")
    public String editUserForm(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        model.addAttribute("user", user);
        model.addAttribute("books", bookRepository.findByUserId(id));
        model.addAttribute("newBook", new Book());
        return "user-detail";
    }

    /**
     * Обновляет информацию о существующем пользователе.
     *
     * @param id идентификатор пользователя для обновления
     * @param name новое имя пользователя
     * @param email новый email пользователя
     * @return перенаправление на страницу деталей обновленного пользователя
     * @throws IllegalArgumentException если пользователь с указанным ID не найден
     */
    @PostMapping("/users/{id}")
    public String updateUser(@PathVariable Long id, @RequestParam String name, @RequestParam String email) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        user.setName(name);
        user.setEmail(email);
        userRepository.save(user);
        return "redirect:/users/" + id;
    }

    /**
     * Добавляет новую книгу пользователю.
     *
     * @param id идентификатор пользователя, которому добавляется книга
     * @param title название книги
     * @param author автор книги
     * @param year год издания книги
     * @return перенаправление на страницу деталей пользователя
     * @throws IllegalArgumentException если пользователь с указанным ID не найден
     */
    @PostMapping("/users/{id}/books")
    public String addBook(@PathVariable Long id, @RequestParam String title, @RequestParam String author,@RequestParam Integer year) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        bookRepository.save(new Book(title, author, year,user));
        return "redirect:/users/" + id;
    }

    /**
     * Удаляет книгу по её идентификатору.
     *
     * @param bookId идентификатор книги для удаления
     * @param userId идентификатор пользователя, владельца книги (используется для перенаправления)
     * @return перенаправление на страницу деталей пользователя
     */
    @PostMapping("/books/{bookId}/delete")
    public String deleteBook(@PathVariable Long bookId, @RequestParam Long userId) {
        bookRepository.deleteById(bookId);
        return "redirect:/users/" + userId;
    }

}
