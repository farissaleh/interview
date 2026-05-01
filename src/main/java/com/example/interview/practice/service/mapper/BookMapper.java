package com.example.interview.practice.service.mapper;

import com.example.interview.practice.dto.BookDTO;
import com.example.interview.practice.repository.model.Book;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookMapper {

    public BookDTO modelToDto(Book book) {
        BookDTO mappedBook = new BookDTO();

        mappedBook.setId(book.getId());
        mappedBook.setTitle(book.getTitle());
        mappedBook.setAuthor(book.getAuthor());
        mappedBook.setCategory(book.getCategory());
        mappedBook.setPrice(book.getPrice());
        mappedBook.setPublishedDate(book.getPublishedDate());
        mappedBook.setInStock(book.getInStock());

        return mappedBook;

    }

    public List<BookDTO> modelToDto(List<Book> books) {
        if (CollectionUtils.isEmpty(books)) {
            return new ArrayList<>();
        }
        return books.stream().map(this::modelToDto).toList();
    }

    public Book dtoToModel(BookDTO bookDTO) {
        Book mappedBook = new Book();

        mappedBook.setId(bookDTO.getId());
        mappedBook.setTitle(bookDTO.getTitle());
        mappedBook.setAuthor(bookDTO.getAuthor());
        mappedBook.setCategory(bookDTO.getCategory());
        mappedBook.setPrice(bookDTO.getPrice());
        mappedBook.setPublishedDate(bookDTO.getPublishedDate());
        mappedBook.setInStock(bookDTO.getInStock());

        return mappedBook;

    }

    public List<Book> dtoToModel(List<BookDTO> books) {
        if (CollectionUtils.isEmpty(books)) {
            return new ArrayList<>();
        }
        return books.stream().map(this::dtoToModel).toList();
    }
}
