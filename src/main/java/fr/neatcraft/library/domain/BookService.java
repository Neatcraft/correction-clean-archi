package fr.neatcraft.library.domain;

import fr.neatcraft.library.outbounding.BookRepository;

public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void register(Book book) {
        this.bookRepository.insert(book);
    }
}
