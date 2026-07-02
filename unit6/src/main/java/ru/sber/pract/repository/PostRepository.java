package ru.sber.pract.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sber.pract.entity.Post;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findAllByOrderByIdDesc();
}
