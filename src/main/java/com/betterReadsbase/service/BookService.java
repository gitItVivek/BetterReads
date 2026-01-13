package com.betterReadsbase.service;

import com.betterReadsbase.entity.Author;
import com.betterReadsbase.entity.Book;
import com.betterReadsbase.repository.AuthorRepository;
import com.betterReadsbase.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    public List<Book> getAllBooks() {
        log.debug("Fetching all books");
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        log.debug("Fetching book by id: {}", id);
        return bookRepository.findById(id).orElse(null);
    }

    public Book createBook(Book book) {
        log.info("Creating book: {}", book.getTitle());
        List<Author>resolvedAuthors = new ArrayList<>();
        for(Author author : book.getAuthors()) {
            Author existingAuthor = authorRepository
                    .findByName(author.getName())
                    .orElseGet(() -> {
                        log.info("Author '{}' not found. Creating new author.", author.getName());
                        Author newAuthor = new Author();
                        newAuthor.setName(author.getName());
                        return authorRepository.save(newAuthor);
                    });
            resolvedAuthors.add(existingAuthor);
        }
        book.setAuthors(resolvedAuthors);

        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book updatedBook) {
        log.info("Updating book with id: {}", id);
        return bookRepository.findById(id)
                .map(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setIsbn(updatedBook.getIsbn());
                    book.setYearPublished(updatedBook.getYearPublished());
                    book.setAuthors(updatedBook.getAuthors());
                    return bookRepository.save(book);
                }).orElse(null);
    }

    public void deleteBook(Long id) {
        log.warn("Deleting book with id: {}", id);
        bookRepository.deleteById(id);
    }

    public List<Book> searchBooksByTitle(String title) {
        log.debug("Searching books with title containing: {}", title);
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
}
