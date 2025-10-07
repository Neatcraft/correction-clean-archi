package fr.neatcraft.library.domain;

import java.util.Locale;
import java.util.UUID;

public interface BookState {
    String getTitle();

    UUID getReference();

    Locale getLanguage();
}
