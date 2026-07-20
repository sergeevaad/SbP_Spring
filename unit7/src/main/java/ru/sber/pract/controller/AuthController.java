package ru.sber.pract.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.sber.pract.entity.Role;
import ru.sber.pract.entity.User;
import ru.sber.pract.repository.UserRepository;

/**
 * Контроллер для обработки аутентификации и регистрации пользователей.
 * Обрабатывает запросы на вход в систему и регистрацию новых пользователей.
 */
@Controller
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Конструктор контроллера аутентификации с внедрением зависимостей.
     *
     * @param userRepository репозиторий для работы с пользователями
     * @param passwordEncoder кодировщик паролей для безопасного хранения
     */
    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Отображает страницу входа в систему.
     *
     * @return имя представления "login" для отображения формы входа
     */
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    /**
     * Отображает страницу регистрации нового пользователя.
     *
     * @return имя представления "register" для отображения формы регистрации
     */
    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    /**
     * Обрабатывает регистрацию нового пользователя.
     * Проверяет уникальность email, кодирует пароль и сохраняет пользователя.
     *
     * @param name имя пользователя
     * @param email электронная почта пользователя
     * @param password пароль пользователя
     * @param model модель Spring для передачи данных в представление
     * @return перенаправление на страницу входа с сообщением об успехе или возврат на страницу регистрации с сообщением об ошибке
     */
 @PostMapping("/register")
    public String register(@RequestParam String name, @RequestParam String email, @RequestParam String password, Model model) {
        if (userRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error", "Пользователь с такой почтой уже зарегистрирован");
            return "register";
        }
        User user = new User(name, email, passwordEncoder.encode(password));
        user.setRole(Role.USER);
        userRepository.save(user);
        return "redirect:/login?registered";
    }
}
