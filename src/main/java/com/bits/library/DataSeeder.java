package com.bits.library;

import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.repository.AuthorRepository;
import com.bits.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataSeeder(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) return;

        // --- 10 Authors ---
        Author orwell    = authorRepository.save(new Author("George Orwell",      "orwell@writers.com",    1903, "British"));
        Author tolkien   = authorRepository.save(new Author("J.R.R. Tolkien",     "tolkien@writers.com",   1892, "British"));
        Author austen    = authorRepository.save(new Author("Jane Austen",         "austen@writers.com",    1775, "British"));
        Author marquez   = authorRepository.save(new Author("Gabriel García Márquez", "marquez@writers.com", 1927, "Colombian"));
        Author dostoevsky = authorRepository.save(new Author("Fyodor Dostoevsky", "dostoevsky@writers.com",1821, "Russian"));
        Author hemingway = authorRepository.save(new Author("Ernest Hemingway",   "hemingway@writers.com", 1899, "American"));
        Author woolf     = authorRepository.save(new Author("Virginia Woolf",     "woolf@writers.com",     1882, "British"));
        Author camus     = authorRepository.save(new Author("Albert Camus",       "camus@writers.com",     1913, "French"));
        Author kafka     = authorRepository.save(new Author("Franz Kafka",        "kafka@writers.com",     1883, "Czech"));
        Author morrison  = authorRepository.save(new Author("Toni Morrison",      "morrison@writers.com",  1931, "American"));

        // --- 10 Books ---
        bookRepository.save(new Book("Nineteen Eighty-Four",        "Dystopian Fiction", 1949, "978-0451524935", orwell));
        bookRepository.save(new Book("Animal Farm",                  "Political Satire",  1945, "978-0451526342", orwell));
        bookRepository.save(new Book("The Lord of the Rings",        "Fantasy",           1954, "978-0544003415", tolkien));
        bookRepository.save(new Book("Pride and Prejudice",          "Romance",           1813, "978-0141439518", austen));
        bookRepository.save(new Book("One Hundred Years of Solitude","Magical Realism",   1967, "978-0060883287", marquez));
        bookRepository.save(new Book("Crime and Punishment",         "Psychological Fiction", 1866, "978-0486415871", dostoevsky));
        bookRepository.save(new Book("The Old Man and the Sea",      "Literary Fiction",  1952, "978-0684801223", hemingway));
        bookRepository.save(new Book("Mrs Dalloway",                 "Modernist Fiction", 1925, "978-0156628709", woolf));
        bookRepository.save(new Book("The Stranger",                 "Absurdist Fiction", 1942, "978-0679720201", camus));
        bookRepository.save(new Book("Beloved",                      "Historical Fiction",1987, "978-1400033416", morrison));

        System.out.println(">>> Sample data seeded: 10 authors and 10 books.");
    }
}
