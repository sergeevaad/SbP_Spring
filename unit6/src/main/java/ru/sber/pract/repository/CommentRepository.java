package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.Comment;

import java.util.List;

/**
 * Репозиторий для работы с сущностью Comment.
 */
public interface CommentRepository extends JpaRepository<Comment, Long> {

    /**
     * Находит все комментарии для указанного поста, отсортированные по идентификатору
     * в порядке возрастания (от старых к новым).
     *
     * @param postId идентификатор поста
     * @return список комментариев, отсортированный по ID
     */
    List<Comment> findByPostIdOrderByIdAsc(Long postId);
}
