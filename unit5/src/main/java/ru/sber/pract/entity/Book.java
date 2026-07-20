package ru.sber.pract.entity;

import jakarta.persistence.*;

/**
 * Сущность, представляющая книгу в системе.
 * Связана с пользователем через отношение Many-to-One.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(name = "year_pub")
    private Integer year;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Book(){

    }

    public Book(String title, String author, Integer year, User user) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
