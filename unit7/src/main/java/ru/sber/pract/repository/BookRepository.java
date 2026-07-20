package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.Book;

import java.util.List;

/**
 * Репозиторий для работы с сущностью Book.
 */
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Находит все книги, принадлежащие пользователю с указанным идентификатором.
     *
     * @param userId идентификатор пользователя
     * @return список книг, принадлежащих пользователю
     */
    List<Book> findByUserId(Long userId);
}
