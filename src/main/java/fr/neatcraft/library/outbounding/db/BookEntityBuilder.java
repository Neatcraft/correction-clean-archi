package fr.neatcraft.library.outbounding.db;

import fr.neatcraft.library.domain.Book;
import fr.neatcraft.library.domain.BookState;

public class BookEntityBuilder {
    public static BookEntity generate(BookState bookState) {
        return new BookEntity(bookState.getReference(), bookState.getTitle(), bookState.getLanguage());
    }
}
