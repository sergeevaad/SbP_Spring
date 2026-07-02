package ru.sber.pract.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.sber.pract.entity.Comment;
import ru.sber.pract.entity.Post;
import ru.sber.pract.repository.PostRepository;

@Service
public class PostService {

    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional
    public Post createPost(String title, String content, String commentAuthor, String commentText) {
        Post post = new Post(title, content);
        if (commentAuthor != null && !commentAuthor.isBlank() && commentText != null && !commentText.isBlank()) {
            post.getComments().add(new Comment(commentAuthor, commentText, post));
        }
        return postRepository.save(post);
    }

    @Transactional
    public void addComment(Long postId, String author, String text) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new IllegalArgumentException("Post not found: " + postId));
        post.getComments().add(new Comment(author, text, post));
    }

}
