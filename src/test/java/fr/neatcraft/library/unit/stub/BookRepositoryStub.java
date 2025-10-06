package fr.neatcraft.library.unit.stub;

import fr.neatcraft.library.BookEntity;
import fr.neatcraft.library.BookRepository;

import java.util.ArrayList;
import java.util.List;

public class BookRepositoryStub implements BookRepository {
    public List<BookEntity> books;

    public BookRepositoryStub() {
        books = new ArrayList<>();
    }

    @Override
    public void insert(BookEntity book) {
        this.books.add(book);
    }
}
