package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostIdOrderByIdAsc(Long postId);
}
