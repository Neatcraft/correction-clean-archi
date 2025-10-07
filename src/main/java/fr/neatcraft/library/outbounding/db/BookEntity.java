package fr.neatcraft.library.outbounding.db;

import fr.neatcraft.library.domain.BookState;

public class BookEntity implements BookState {
    private final String title;

    public BookEntity(String title) {
        this.title = title;
    }

    @Override
    public String getTitle() {
        return this.title;
    }
}
