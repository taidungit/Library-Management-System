package com.dungmount.book_service.query.controller;

import java.util.List;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dungmount.book_service.query.model.BookResDto;
import com.dungmount.book_service.query.queries.GetAllBookQuery;
import com.dungmount.book_service.query.queries.GetBookDetailQuery;

@RestController
@RequestMapping("/api/v1/books")
public class BookQueryController {

    private QueryGateway queryGateway;

    public BookQueryController(QueryGateway queryGateway){
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public List<BookResDto> getAllBooks(){
        GetAllBookQuery query = new GetAllBookQuery();
        return  queryGateway.query(query, ResponseTypes.multipleInstancesOf(BookResDto.class)).join();
    }

    @GetMapping("{bookId}")
    public BookResDto getBookDetail(@PathVariable String bookId){
        GetBookDetailQuery query = new GetBookDetailQuery(bookId);
        return queryGateway.query(query,ResponseTypes.instanceOf(BookResDto.class)).join();
    }
}