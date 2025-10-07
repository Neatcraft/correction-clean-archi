package fr.neatcraft.library.inbounding;

import fr.neatcraft.library.domain.BookState;

public class BookResource implements BookState {
    private final String title;

    public BookResource(String title) {
        this.title = title;
    }
    @Override
    public String getTitle() {
        return this.title;
    }
}
