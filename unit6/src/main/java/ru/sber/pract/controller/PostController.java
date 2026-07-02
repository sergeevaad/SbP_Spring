package ru.sber.pract.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.sber.pract.entity.Post;
import ru.sber.pract.repository.PostRepository;
import ru.sber.pract.services.PostService;

@Controller
public class PostController {

    private final PostRepository postRepository;
    private final PostService postService;

    @Autowired
    public PostController(PostRepository postRepository, PostService postService) {
        this.postRepository = postRepository;
        this.postService = postService;
    }

    @GetMapping("/posts")
    public String listPosts(Model model) {
        model.addAttribute("posts", postRepository.findAllByOrderByIdDesc());
        return "posts";
    }

    @PostMapping("/posts")
    public String createPost(@RequestParam String title, @RequestParam String content, @RequestParam(required = false) String commentAuthor, @RequestParam(required = false) String commentText) {
        Post post = postService.createPost(title, content, commentAuthor, commentText);
        return "redirect:/posts/" + post.getId();
    }

    @GetMapping("/posts/{id}")
    public String postDetail(@PathVariable Long id, Model model) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found: " + id));
        model.addAttribute("post", post);
        return "post-detail";
    }

    @PostMapping("/posts/{id}/comments")
    public String addComment(@PathVariable Long id, @RequestParam String author, @RequestParam String text) {
        postService.addComment(id, author, text);
        return "redirect:/posts/" + id;
    }

}
