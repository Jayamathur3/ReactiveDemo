package com.wipro.ReactiveDemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.wipro.ReactiveDemo.model.Book;
import com.wipro.ReactiveDemo.repository.BookRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookService {

    @Autowired
    BookRepository repository;

    public Flux<Book> getBook() {
        return repository.findAll();
    }

    public Mono<Book> getSingleBook(long id) {
        return repository.findById(id);
    }

    public Mono<Book> addBook(Book obj) {
        return repository.save(obj);
    }
    public Mono<Book> getSingleBookV2(long id) {
        return repository.findById(id)
                .switchIfEmpty(                          // ← handle empty first
                    Mono.error(new RuntimeException("book is not found!"))
                )
                .onErrorResume(ex -> {                   // ← then catch the error
                    Book errorBook = new Book();
                    errorBook.setTitle(ex.getMessage());
                    return Mono.just(errorBook);
                });
    }

    
    
}