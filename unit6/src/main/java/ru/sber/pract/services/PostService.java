package ru.sber.pract.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.sber.pract.entity.Comment;
import ru.sber.pract.entity.Post;
import ru.sber.pract.repository.PostRepository;

/**
 * Сервисный класс для управления постами и комментариями.
 */
@Service
public class PostService {

    private final PostRepository postRepository;

    /**
     * Конструктор сервиса с внедрением репозитория постов.
     *
     * @param postRepository репозиторий для работы с постами
     */
    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    /**
     * Создает новый пост с возможностью добавления первого комментария.
     *
     * @param title заголовок поста
     * @param content содержание поста
     * @param commentAuthor автор комментария
     * @param commentText текст комментария
     * @return созданный и сохраненный пост
     */
    @Transactional
    public Post createPost(String title, String content, String commentAuthor, String commentText) {
        Post post = new Post(title, content);
        if (commentAuthor != null && !commentAuthor.isBlank() && commentText != null && !commentText.isBlank()) {
            post.getComments().add(new Comment(commentAuthor, commentText, post));
        }
        return postRepository.save(post);
    }

    /**
     * Добавляет комментарий к существующему посту.
     *
     * @param postId идентификатор поста, к которому добавляется комментарий
     * @param author автор комментария
     * @param text текст комментария
     * @throws IllegalArgumentException если пост с указанным ID не найден
     */
    @Transactional
    public void addComment(Long postId, String author, String text) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new IllegalArgumentException("Post not found: " + postId));
        post.getComments().add(new Comment(author, text, post));
    }

}
