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

/**
 * Контроллер для управления постами блога и комментариями к ним.
 */
@Controller
public class PostController {

    private final PostRepository postRepository;
    private final PostService postService;

    /**
     * Конструктор контроллера с внедрением зависимостей.
     *
     * @param postRepository репозиторий для работы с сущностями Post
     * @param postService сервис для выполнения бизнес-логики постов
     */
    @Autowired
    public PostController(PostRepository postRepository, PostService postService) {
        this.postRepository = postRepository;
        this.postService = postService;
    }

    /**
     * Отображает список всех постов.
     * Посты сортируются по идентификатору в порядке убывания.
     *
     * @param model модель Spring для передачи данных в представление
     * @return имя представления "posts" для отображения списка постов
     */
    @GetMapping("/posts")
    public String listPosts(Model model) {
        model.addAttribute("posts", postRepository.findAllByOrderByIdDesc());
        return "posts";
    }

    /**
     * Создает новый пост с возможностью добавления первого комментария.
     *
     * @param title заголовок поста (обязательный параметр)
     * @param content содержание поста (обязательный параметр)
     * @param commentAuthor автор первого комментария (необязательный параметр)
     * @param commentText текст первого комментария (необязательный параметр)
     * @return перенаправление на страницу деталей созданного поста
     */
    @PostMapping("/posts")
    public String createPost(@RequestParam String title, @RequestParam String content, @RequestParam(required = false) String commentAuthor, @RequestParam(required = false) String commentText) {
        Post post = postService.createPost(title, content, commentAuthor, commentText);
        return "redirect:/posts/" + post.getId();
    }

    /**
     * Отображает детальную информацию о посте и список комментариев к нему.
     *
     * @param id идентификатор поста
     * @param model модель Spring для передачи данных в представление
     * @return имя представления "post-detail" для отображения деталей поста
     * @throws IllegalArgumentException если пост с указанным ID не найден
     */
    @GetMapping("/posts/{id}")
    public String postDetail(@PathVariable Long id, Model model) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found: " + id));
        model.addAttribute("post", post);
        return "post-detail";
    }

    /**
     * Добавляет новый комментарий к существующему посту.
     *
     * @param id идентификатор поста, к которому добавляется комментарий
     * @param author автор комментария
     * @param text текст комментария
     * @return перенаправление на страницу деталей поста
     */
    @PostMapping("/posts/{id}/comments")
    public String addComment(@PathVariable Long id, @RequestParam String author, @RequestParam String text) {
        postService.addComment(id, author, text);
        return "redirect:/posts/" + id;
    }

}
