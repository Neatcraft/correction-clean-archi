package fr.neatcraft.library;

public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void register(BookEntity book) {
        this.bookRepository.insert(book);
    }
}
