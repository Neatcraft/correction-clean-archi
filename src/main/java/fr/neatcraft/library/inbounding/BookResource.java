package fr.neatcraft.library.inbounding;

import fr.neatcraft.library.domain.BookState;

import java.util.Locale;
import java.util.UUID;

public class BookResource implements BookState {
    private final UUID reference;
    private final String title;
    private final Locale language;

    public BookResource(UUID reference, String title, Locale language) {
        this.reference = reference;
        this.title = title;
        this.language = language;
    }

    @Override
    public UUID getReference() {
        return this.reference;
    }

    @Override
    public Locale getLanguage() {
        return this.language;
    }

    @Override
    public String getTitle() {
        return this.title;
    }
}
