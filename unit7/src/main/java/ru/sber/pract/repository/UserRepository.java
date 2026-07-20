package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для работы с сущностью User.
 */
public interface UserRepository extends JpaRepository<User, Long> {
    /**
     * Находит всех пользователей, отсортированных по имени в алфавитном порядке.
     *
     * @return список пользователей, отсортированный по имени.
     */
    List<User> findAllByOrderByNameAsc();

    /**
     * Находит пользователя по его электронной почте.
     *
     * @param email электронная почта пользователя
     * @return Optional, содержащий найденного пользователя.
     */
    Optional<User> findByEmail(String email);
}
