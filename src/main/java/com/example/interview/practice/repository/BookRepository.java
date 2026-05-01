package com.example.interview.practice.repository;

import com.example.interview.practice.dto.BookDTO;
import com.example.interview.practice.exceptions.NotFoundException;
import com.example.interview.practice.repository.model.Book;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.Comparator;
import java.util.List;

@Repository
public class BookRepository {

    private final List<Book> books; // TODO HasMap, if needed to order use LinkedHashMap

    public BookRepository() {
        ObjectMapper objectMapper = new ObjectMapper();

        try (InputStream is = TypeReference.class.getResourceAsStream("/data/books.json")) {
            this.books = objectMapper.readValue(is, new TypeReference<>() {
            });

        } catch (Exception e) {
            throw new RuntimeException("Unable to parse JSON");
        }
    }

    public List<Book> findAll() {
        return this.books;
    }

    public Book findBy(Long id) {
        return this.books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(NotFoundException::new);
    }

    private Long getNextId(){
        Long lastId = this.books.stream()
                .map(Book::getId)
                .max(Comparator.naturalOrder())
                .orElse(1L);
        return lastId+1;
    }

    public Book save(Book book) {
        Long nextId = this.getNextId();
        book.setId(nextId);
        this.books.add(book);

        return book;
    }

    public void update(Long id, Book book) {
        Book oldBook = findBy(id);
        this.books.remove(oldBook);
        book.setId(id);
        this.books.add(book);
    }

    public void remove(Long id){
        this.books.remove(findBy(id));
    }
}
