package com.example.bookapp;

import com.example.bookapp.entity.Author;
import com.example.bookapp.entity.Book;
import com.example.bookapp.repository.BookRepository;
import com.example.bookapp.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Author sampleAuthor;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        sampleAuthor = new Author("J.K. Rowling", "jk@mail.com", "British", "Bio");
        sampleAuthor.setId(1L);
    }

    @Test
    public void testGetAllBooks() {
        Book b1 = new Book("Harry Potter", "Fantasy", 499.0, 1997, sampleAuthor);
        Book b2 = new Book("1984", "Dystopian", 299.0, 1949, sampleAuthor);

        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(b1, b2));

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        assertEquals("Harry Potter", result.get(0).getTitle());
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }

    @Test
    public void testGetBookById() {
        Book book = new Book("Pride and Prejudice", "Romance", 249.0, 1813, sampleAuthor);
        book.setId(3L);

        when(bookRepository.findById(3L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(3L);

        assertNotNull(result);
        assertEquals("Pride and Prejudice", result.getTitle());
        assertEquals(249.0, result.getPrice());
    }

    @Test
    public void testGetBookById_NotFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        Book result = bookService.getBookById(999L);

        assertNull(result);
    }

    @Test
    public void testSaveBook() {
        Book book = new Book("The Great Gatsby", "Literary Fiction", 319.0, 1925, sampleAuthor);

        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookService.saveBook(book);

        assertNotNull(result);
        assertEquals("The Great Gatsby", result.getTitle());
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    public void testUpdateBook() {
        Book book = new Book("War and Peace", "Historical Fiction", 599.0, 1869, sampleAuthor);
        book.setId(5L);

        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookService.updateBook(book);

        assertEquals("War and Peace", result.getTitle());
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    public void testDeleteBook() {
        doNothing().when(bookRepository).deleteById(2L);

        bookService.deleteBook(2L);

        verify(bookRepository, times(1)).deleteById(2L);
    }
}
