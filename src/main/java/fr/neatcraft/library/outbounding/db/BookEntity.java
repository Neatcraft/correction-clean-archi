package fr.neatcraft.library.outbounding.db;

import fr.neatcraft.library.domain.BookState;

import java.util.UUID;

public class BookEntity implements BookState {
    private final UUID reference;
    private final String title;

    public BookEntity(UUID reference, String title) {
        this.reference = reference;
        this.title = title;
    }

    @Override
    public UUID getReference() {
        return this.reference;
    }

    @Override
    public String getTitle() {
        return this.title;
    }
}
