package fr.neatcraft.library.inbounding;

import fr.neatcraft.library.domain.BookState;

import java.util.UUID;

public class BookResource implements BookState {
    private final UUID reference;
    private final String title;

    public BookResource(UUID reference, String title) {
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
