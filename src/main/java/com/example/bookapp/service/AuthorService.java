package com.example.bookapp.service;

import com.example.bookapp.entity.Author;
import com.example.bookapp.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    // READ - Get all authors
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // READ - Get author by ID
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id).orElse(null);
    }

    // READ - Get author by email
    public Author getAuthorByEmail(String email) {
        return authorRepository.findByEmail(email);
    }

    // CREATE - Save new author
    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }

    // UPDATE - Update existing author
    public Author updateAuthor(Author author) {
        return authorRepository.save(author);
    }

    // DELETE - Delete author by ID
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }

    // SEARCH - by name keyword
    public List<Author> searchByName(String keyword) {
        return authorRepository.searchByName(keyword);
    }
}
