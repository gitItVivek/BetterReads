package com.betterReadsbase.service;

import com.betterReadsbase.entity.Author;
import com.betterReadsbase.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public List<Author> getAllAuthors() {
        log.debug("Fetching all authors");
        return authorRepository.findAll();
    }

    public Author getAuthorById(Long id) {
        log.debug("Fetching author by id: {}", id);
        return authorRepository.findById(id).orElse(null);
    }

    public Author createAuthor(Author author) {
        log.info("Creating author: {}", author.getName());
        return authorRepository.save(author);
    }

    public Author updateAuthor(Long id, Author updatedAuthor) {
        log.info("Updating author with id: {}", id);
        return authorRepository.findById(id)
                .map(author -> {
                    author.setName(updatedAuthor.getName());
                    return authorRepository.save(author);
                }).orElse(null);
    }

    public void deleteAuthor(Long id) {
        log.warn("Deleting author with id: {}", id);
        authorRepository.deleteById(id);
    }
}
