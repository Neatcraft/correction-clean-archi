package fr.neatcraft.library.unit;

import fr.neatcraft.library.BookBuilder;
import fr.neatcraft.library.BookRepository;
import fr.neatcraft.library.BookService;
import fr.neatcraft.library.unit.stub.BookRepositoryStub;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class registerBookTest {

    @Test
    @DisplayName("Should register book when ok")
    public void should_register_book_when_ok() {
        var repository = new BookRepositoryStub();
        var service = new BookService(repository);

        service.register(BookBuilder.createBook());

        Assertions.assertEquals(1, repository.books.size());
    }
}
