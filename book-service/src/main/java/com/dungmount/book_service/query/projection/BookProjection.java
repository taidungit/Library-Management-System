package com.dungmount.book_service.query.projection;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import com.dungmount.book_service.command.data.Book;
import com.dungmount.book_service.command.data.BookRepository;
import com.dungmount.book_service.query.model.BookResDto;
import com.dungmount.book_service.query.queries.GetAllBookQuery;
import com.dungmount.book_service.query.queries.GetBookDetailQuery;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookProjection {

    private BookRepository bookRepository;
    public BookProjection( BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    @QueryHandler
    public List<BookResDto> handle(GetAllBookQuery query){
        List<Book> list = bookRepository.findAll();
        List<BookResDto> listBookResponse = new ArrayList<>();
        list.forEach(book -> {
            BookResDto model = new BookResDto();
            BeanUtils.copyProperties(book,model);
            listBookResponse.add(model);
        });
        return listBookResponse;
    }

    @QueryHandler
    public BookResDto handle(GetBookDetailQuery query) throws Exception {

        Book book = bookRepository.findById(query.getId()).orElseThrow(() -> new Exception("Book not found with id: " + query.getId()));
        BookResDto model = new BookResDto();
        BeanUtils.copyProperties(book,model);
        return model;
    }
}