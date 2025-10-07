package fr.neatcraft.library.unit;

import fr.neatcraft.library.domain.Book;
import fr.neatcraft.library.inbounding.BookResource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class registerBookTest {

    @Test
    @DisplayName("Should register book when ok")
    public void should_register_book_when_ok() {
        var sutBuilder = new BookSutBuilder();
        var service = sutBuilder.build();

        service.register(new Book(new BookResource(UUID.randomUUID(), "title", Locale.FRENCH)));

        assertEquals(1, sutBuilder.bookDao.books.size());
    }

    @Test
    @DisplayName("Should register book title when is filled")
    public void should_register_book_title_when_is_filled() {
        var sutBuilder = new BookSutBuilder();
        var service = sutBuilder.build();
        var title = "zoldoaoad";

        service.register(new Book(new BookResource(UUID.randomUUID(), title, Locale.FRENCH)));

        var actual = sutBuilder.bookDao.books.get(0);

        assertEquals(title, actual.getTitle());
    }

    @Test
    @DisplayName("Should register book with reference when is valid")
    public void should_register_book_with_reference_when_is_empty() {
        var sutBuilder = new BookSutBuilder();
        var service = sutBuilder.build();
        var reference = UUID.randomUUID();

        service.register(new Book(new BookResource(reference, "", Locale.FRENCH)));

        assertEquals(reference, sutBuilder.bookDao.books.get(0).getReference());
    }

    @Test
    @DisplayName("Should register book with language when is valid")
    public void should_register_book_with_language_when_is_valid() {
        var sutBuilder = new BookSutBuilder();
        var service = sutBuilder.build();
        var language = Locale.FRENCH;

        service.register(new Book(new BookResource(UUID.randomUUID(), "", language)));

        assertEquals(language, sutBuilder.bookDao.books.get(0).getLanguage());
    }
}
