package fr.neatcraft.library.domain;

import fr.neatcraft.library.inbounding.BookResource;

public class Book {
    private final BookState state;

    public Book(BookState state) {
        this.state = state;
    }

    public BookState getState() {
        return this.state;
    }
}
