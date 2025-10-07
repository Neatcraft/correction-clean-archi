package fr.neatcraft.library.outbounding.db;

import fr.neatcraft.library.domain.BookState;

import java.util.Locale;
import java.util.UUID;

public class BookEntity implements BookState {
    private final UUID reference;
    private final String title;
    private final Locale language;

    public BookEntity(UUID reference, String title, Locale language) {
        this.reference = reference;
        this.title = title;
        this.language = language;
    }

    @Override
    public UUID getReference() {
        return this.reference;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public Locale getLanguage() {
        return this.language;
    }
}
