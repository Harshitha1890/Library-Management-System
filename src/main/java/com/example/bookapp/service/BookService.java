package com.example.bookapp.service;

import com.example.bookapp.entity.Book;
import com.example.bookapp.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // READ - Get all books (uses inner join custom query)
    public List<Book> getAllBooks() {
        return bookRepository.findAllBooksWithAuthors();
    }

    // READ - Get book by ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    // CREATE - Save new book
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    // UPDATE - Update existing book
    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    // DELETE - Delete book by ID
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    // READ - Get books by author
    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findBooksByAuthorId(authorId);
    }

    // READ - Get books by genre
    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }
}
