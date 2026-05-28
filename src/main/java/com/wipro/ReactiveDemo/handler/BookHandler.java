package com.wipro.ReactiveDemo.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import com.wipro.ReactiveDemo.model.Book;
import com.wipro.ReactiveDemo.service.BookService;
import reactor.core.publisher.Mono;

@Component
public class BookHandler {

    @Autowired
    BookService service;

    // GET ALL
    public Mono<ServerResponse> getBooksList(ServerRequest req) {
    	System.out.println(">>> Request handled by: HANDLER + ROUTER");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(service.getBook(), Book.class);
    }

    // GET BY ID
    public Mono<ServerResponse> getBookData(ServerRequest req) {
        Long id = Long.parseLong(req.pathVariable("id"));
        return service.getSingleBookV2(id)
                .flatMap(book ->
                        ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(book)
                )
                .switchIfEmpty(ServerResponse.notFound().build());
    }

    // POST
    
 // BookHandler.java - saveBook()
    public Mono<ServerResponse> saveBook(ServerRequest request) {
        return request.bodyToMono(Book.class)
                .flatMap(book -> service.addBook(book)) // unwrap first
                .flatMap(savedBook ->
                        ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(savedBook)
                );
    }
}