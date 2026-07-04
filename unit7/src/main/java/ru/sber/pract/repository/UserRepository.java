package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findAllByOrderByNameAsc();
    Optional<User> findByEmail(String email);
}
