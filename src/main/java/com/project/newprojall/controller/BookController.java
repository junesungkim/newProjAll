package com.project.newprojall.controller;

import com.project.newprojall.entity.Book;
import com.project.newprojall.entity.Review;
import com.project.newprojall.service.BookService;
import com.project.newprojall.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    private final ReviewService reviewService;

    @GetMapping("/")
    public String home(Model model) {
        List<Book> books = bookService.findAll();
        model.addAttribute("books", books);
        return "home";
    }

    @GetMapping("/detail/{id}")
    public String getDetails(@PathVariable Long id, Model model) {
        Optional<Book> bookOptional = bookService.findById(id);
        if(bookOptional.isPresent()) {
            Book book = bookOptional.get();
            model.addAttribute("book", book);

            //평점계산
//            double averageRating = book.getReviews().stream()
//                    .mapToInt(Review::getRating)
//                    .average()
//                    .orElse(0.0);
//            String formattedAverageRating = String.format("%.1f", averageRating);
//            model.addAttribute("averageRating", formattedAverageRating);
            Double averageRating = reviewService.reviewRating(book.getId());
            if(averageRating!=null) {
                String formattedAverageRating = String.format("%.1f", averageRating);
                model.addAttribute("averageRating", formattedAverageRating);
            }else{
                model.addAttribute("averageRating", "평점이 없습니다.");
            }
            return "detail";
        }else{
            return "redirect:/";
        }
    }

    @PostMapping("/register")
    public String reviewRegister(@RequestParam("book_id") Long book_id, Review review) {
        Book book = bookService.findById(book_id).orElseThrow(()->new IllegalArgumentException("Invalid book id:"+book_id));
        review.setBook(book);
        review.setCreatedAt(LocalDateTime.now());
        reviewService.save(review);
        return "redirect:/detail/" + book.getId();
    }

    @PostMapping("/deleteReview")
    public String deleteReview(@RequestParam("book_id") Long book_id, Long review_id) {
        reviewService.deleteReviewById(review_id);
        return "redirect:/detail/" + book_id;
    }
}
