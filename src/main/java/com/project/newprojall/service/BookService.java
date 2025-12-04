package com.project.newprojall.service;

import com.project.newprojall.entity.Book;
import com.project.newprojall.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }
    public void delete(Book book) {
        bookRepository.delete(book);
    }

    public void save(Book book) {
        if(book.getId() == null) {
           book.setCreatedAt(LocalDateTime.now());//update
        }
        bookRepository.save(book);//insert
    }
}
