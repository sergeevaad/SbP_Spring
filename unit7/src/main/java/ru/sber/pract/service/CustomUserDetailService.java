package ru.sber.pract.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.sber.pract.entity.User;
import ru.sber.pract.repository.UserRepository;

import java.util.List;

/**
 * Сервис для загрузки пользовательских данных при аутентификации.
 */
@Service
public class CustomUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    /**
     * Конструктор сервиса с внедрением репозитория пользователей.
     *
     * @param userRepository репозиторий для поиска пользователей по email
     */
    public CustomUserDetailService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    /**
     * Загружает данные пользователя по его email для аутентификации.
     * Преобразует сущность User в объект UserDetails Spring Security.
     *
     * @param email электронная почта пользователя
     * @return объект UserDetails с данными для аутентификации
     * @throws UsernameNotFoundException если пользователь с указанным email не найден
     */
    @Override
    public UserDetails loadUserByUsername(String email){
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())))
                .build();
    }
}
