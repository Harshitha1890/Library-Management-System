package com.example.bookapp.controller;

import com.example.bookapp.entity.Book;
import com.example.bookapp.entity.Author;
import com.example.bookapp.service.BookService;
import com.example.bookapp.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;

    // READ - List all books (inner join with authors)
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("pageTitle", "All Books");
        return "book-list";
    }

    // CREATE - Show add form
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("formTitle", "Add New Book");
        model.addAttribute("action", "/books/save");
        return "book-form";
    }

    // CREATE - Handle form submission
    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book,
                           @RequestParam("authorId") Long authorId,
                           RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(authorId);
            book.setAuthor(author);
            bookService.saveBook(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving book: " + e.getMessage());
        }
        return "redirect:/books";
    }

    // UPDATE - Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id);
        if (book == null) {
            return "redirect:/books";
        }
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("book", book);
        model.addAttribute("authors", authors);
        model.addAttribute("formTitle", "Edit Book");
        model.addAttribute("action", "/books/update");
        return "book-form";
    }

    // UPDATE - Handle update submission
    @PostMapping("/update")
    public String updateBook(@ModelAttribute Book book,
                              @RequestParam("authorId") Long authorId,
                              RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(authorId);
            book.setAuthor(author);
            bookService.updateBook(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating book: " + e.getMessage());
        }
        return "redirect:/books";
    }

    // DELETE - Delete book
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("successMessage", "Book deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting book.");
        }
        return "redirect:/books";
    }
}
