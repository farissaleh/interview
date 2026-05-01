package com.example.interview.practice.service;

import com.example.interview.practice.dto.BookDTO;
import com.example.interview.practice.repository.BookRepository;
import com.example.interview.practice.repository.model.Book;
import com.example.interview.practice.service.mapper.BookMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    public List<BookDTO> findAll() {
        return bookMapper.modelToDto(bookRepository.findAll());
    }

    public BookDTO findBy(Long id) {
        return bookMapper.modelToDto(bookRepository.findBy(id));
    }

    public BookDTO save(BookDTO bookDto) {
        Book book = bookMapper.dtoToModel(bookDto);
        Book newBook = bookRepository.save(book);

        return bookMapper.modelToDto(newBook);
    }

    public void update(Long id, BookDTO bookDto) {
        Book book = bookMapper.dtoToModel(bookDto);
        bookRepository.update(id, book);
    }

    public void remove(Long id) {
        bookRepository.remove(id);
    }

}
