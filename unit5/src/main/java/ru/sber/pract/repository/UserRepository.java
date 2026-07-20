package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.User;

import java.util.List;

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
}
