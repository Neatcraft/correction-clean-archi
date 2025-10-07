package fr.neatcraft.library.unit;

import fr.neatcraft.library.domain.Book;
import fr.neatcraft.library.inbounding.BookResource;
import fr.neatcraft.library.outbounding.BookRepository;
import fr.neatcraft.library.outbounding.db.BookEntityBuilder;
import fr.neatcraft.library.domain.BookService;
import fr.neatcraft.library.unit.stub.BookDaoStub;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class registerBookTest {

    @Test
    @DisplayName("Should register book when ok")
    public void should_register_book_when_ok() {
        var dao = new BookDaoStub();
        var repository = new BookRepository(dao);
        var service = new BookService(repository);

        service.register(new Book(new BookResource("title")));

        Assertions.assertEquals(1, dao.books.size());
    }

    @Test
    @DisplayName("Should register book title when is filled")
    public void should_register_book_title_when_is_filled() {
        var dao = new BookDaoStub();
        var repository = new BookRepository(dao);
        var service = new BookService(repository);
        var title = "zoldoaoad";

        service.register(new Book(new BookResource(title)));

        var actual = dao.books.get(0);

        Assertions.assertEquals(title, actual.getTitle());
    }
}
