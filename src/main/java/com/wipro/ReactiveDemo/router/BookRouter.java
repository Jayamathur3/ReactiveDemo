package com.wipro.ReactiveDemo.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import com.wipro.ReactiveDemo.handler.BookHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class BookRouter {

    @Bean
    public RouterFunction<ServerResponse> routes(BookHandler handler) {
        return route(GET("/router/books"),       handler::getBooksList)
            .andRoute(GET("/router/books/{id}"), handler::getBookData)
            .andRoute(POST("/router/add"),       handler::saveBook);
    }
}