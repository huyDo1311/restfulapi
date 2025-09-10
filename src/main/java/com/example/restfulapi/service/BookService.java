package com.example.restfulapi.service;

import com.example.restfulapi.enity.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BookService {
    private Map<Long, Book> books = new HashMap<>();
    private long nextId = 1;

    public Book add(Book book){
        book.setId(nextId++);
        books.put(book.getId(),book);
        return book;
    }

    public List<Book> searchByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getAuthor() != null && b.getAuthor().equalsIgnoreCase(author)) {
                result.add(b);
            }
        }
        return result;
    }

}
