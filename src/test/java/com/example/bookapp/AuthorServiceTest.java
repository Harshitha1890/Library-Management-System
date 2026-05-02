package com.example.bookapp;

import com.example.bookapp.entity.Author;
import com.example.bookapp.repository.AuthorRepository;
import com.example.bookapp.service.AuthorService;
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

public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllAuthors() {
        Author a1 = new Author("J.K. Rowling", "jk@mail.com", "British", "Bio1");
        Author a2 = new Author("George Orwell", "go@mail.com", "British", "Bio2");

        when(authorRepository.findAll()).thenReturn(Arrays.asList(a1, a2));

        List<Author> result = authorService.getAllAuthors();

        assertEquals(2, result.size());
        assertEquals("J.K. Rowling", result.get(0).getName());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    public void testGetAuthorById() {
        Author author = new Author("Mark Twain", "mt@mail.com", "American", "Bio");
        author.setId(1L);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Author result = authorService.getAuthorById(1L);

        assertNotNull(result);
        assertEquals("Mark Twain", result.getName());
        assertEquals("American", result.getNationality());
    }

    @Test
    public void testGetAuthorById_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        Author result = authorService.getAuthorById(99L);

        assertNull(result);
    }

    @Test
    public void testSaveAuthor() {
        Author author = new Author("Jane Austen", "ja@mail.com", "British", "Bio");

        when(authorRepository.save(author)).thenReturn(author);

        Author result = authorService.saveAuthor(author);

        assertNotNull(result);
        assertEquals("Jane Austen", result.getName());
        verify(authorRepository, times(1)).save(author);
    }

    @Test
    public void testUpdateAuthor() {
        Author author = new Author("Ernest Hemingway", "eh@mail.com", "American", "Bio");
        author.setId(5L);

        when(authorRepository.save(author)).thenReturn(author);

        Author result = authorService.updateAuthor(author);

        assertEquals("Ernest Hemingway", result.getName());
        verify(authorRepository, times(1)).save(author);
    }

    @Test
    public void testDeleteAuthor() {
        doNothing().when(authorRepository).deleteById(1L);

        authorService.deleteAuthor(1L);

        verify(authorRepository, times(1)).deleteById(1L);
    }
}
