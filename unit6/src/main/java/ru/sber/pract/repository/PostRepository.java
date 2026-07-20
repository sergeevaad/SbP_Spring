package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.Post;

import java.util.List;

/**
 * Репозиторий для работы с сущностью Post.
 */
public interface PostRepository extends JpaRepository<Post, Long> {

    /**
     * Находит все посты, отсортированные по идентификатору в порядке убывания.
     * Используется для отображения последних созданных постов первыми.
     *
     * @return список постов, отсортированный по ID
     */
    List<Post> findAllByOrderByIdDesc();
}
