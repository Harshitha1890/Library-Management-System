package com.example.bookapp;

import com.example.bookapp.entity.Author;
import com.example.bookapp.entity.Book;
import com.example.bookapp.repository.AuthorRepository;
import com.example.bookapp.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only populate if database is empty
        if (authorRepository.count() == 0) {

            // ---- Create 10 Authors ----
            Author a1 = authorRepository.save(new Author("J.K. Rowling", "jk.rowling@mail.com", "British", "Famous for Harry Potter series."));
            Author a2 = authorRepository.save(new Author("George Orwell", "g.orwell@mail.com", "British", "Author of dystopian classics."));
            Author a3 = authorRepository.save(new Author("Agatha Christie", "agatha@mail.com", "British", "Queen of mystery novels."));
            Author a4 = authorRepository.save(new Author("Mark Twain", "m.twain@mail.com", "American", "Famous American humorist and novelist."));
            Author a5 = authorRepository.save(new Author("Leo Tolstoy", "l.tolstoy@mail.com", "Russian", "Russian author of epic novels."));
            Author a6 = authorRepository.save(new Author("Jane Austen", "j.austen@mail.com", "British", "Known for Pride and Prejudice."));
            Author a7 = authorRepository.save(new Author("Ernest Hemingway", "hemingway@mail.com", "American", "Nobel Prize winning author."));
            Author a8 = authorRepository.save(new Author("F. Scott Fitzgerald", "fitzgerald@mail.com", "American", "Author of The Great Gatsby."));
            Author a9 = authorRepository.save(new Author("Rabindranath Tagore", "tagore@mail.com", "Indian", "First non-European Nobel Prize winner in Literature."));
            Author a10 = authorRepository.save(new Author("Gabriel Garcia Marquez", "marquez@mail.com", "Colombian", "Pioneer of magical realism."));

            // ---- Create 10 Books ----
            bookRepository.save(new Book("Harry Potter and the Sorcerer's Stone", "Fantasy", 499.00, 1997, a1));
            bookRepository.save(new Book("1984", "Dystopian", 299.00, 1949, a2));
            bookRepository.save(new Book("Murder on the Orient Express", "Mystery", 349.00, 1934, a3));
            bookRepository.save(new Book("The Adventures of Tom Sawyer", "Adventure", 199.00, 1876, a4));
            bookRepository.save(new Book("War and Peace", "Historical Fiction", 599.00, 1869, a5));
            bookRepository.save(new Book("Pride and Prejudice", "Romance", 249.00, 1813, a6));
            bookRepository.save(new Book("The Old Man and the Sea", "Literary Fiction", 279.00, 1952, a7));
            bookRepository.save(new Book("The Great Gatsby", "Literary Fiction", 319.00, 1925, a8));
            bookRepository.save(new Book("Gitanjali", "Poetry", 149.00, 1910, a9));
            bookRepository.save(new Book("One Hundred Years of Solitude", "Magical Realism", 429.00, 1967, a10));

            System.out.println("========================================");
            System.out.println("  Sample data loaded: 10 Authors + 10 Books");
            System.out.println("========================================");
        }
    }
}
