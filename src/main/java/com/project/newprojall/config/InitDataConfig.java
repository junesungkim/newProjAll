package com.project.newprojall.config;

import com.project.newprojall.entity.Book;
import com.project.newprojall.entity.Review;
import com.project.newprojall.repository.ReviewRepository;
import com.project.newprojall.service.BookService;
import com.project.newprojall.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class InitDataConfig implements CommandLineRunner {
    @Autowired
    private BookService bookService;

    @Autowired
    private ReviewService reviewService;

    @Override
    public void run(String... args) throws Exception {
        List<Book> books = bookService.findAll();
        if(books.size()==0) {
            Book book1 = new Book();
            book1.setSubject("하루만에 끝내는 자바");
            book1.setPrice(30000);
            book1.setAuthor("나문희");
            book1.setPage(583);
            bookService.save(book1);
            System.out.println("1");
            Book book2 = new Book();
            book2.setSubject("무적도1");
            book2.setPrice(9000);
            book2.setAuthor("천봉");
            book2.setPage(300);
            bookService.save(book2);
            System.out.println("2");

            Review review1 = new Review();
            review1.setContent("재미있네요");
            review1.setRating(4);
            review1.setCreatedAt(LocalDateTime.now());
            review1.setBook(book1);
            reviewService.save(review1);

            Review review2 = new Review();
            review2.setContent("설명이 아주 잘되어 있어요.");
            review2.setRating(5);
            review2.setCreatedAt(LocalDateTime.now());
            review2.setBook(book1);
            reviewService.save(review2);

            Review review3 = new Review();
            review3.setContent("역시 천봉 아주 좋아요.");
            review3.setRating(5);
            review3.setCreatedAt(LocalDateTime.now());
            review3.setBook(book2);
            reviewService.save(review3);
        }
    }
}
