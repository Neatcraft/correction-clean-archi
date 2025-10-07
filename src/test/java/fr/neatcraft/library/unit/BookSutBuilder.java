package fr.neatcraft.library.unit;

import fr.neatcraft.library.domain.BookService;
import fr.neatcraft.library.outbounding.BookRepository;
import fr.neatcraft.library.unit.stub.BookDaoStub;

public class BookSutBuilder {
    public final BookDaoStub bookDao;

    BookSutBuilder() {
        this.bookDao = new BookDaoStub();
    }

    public BookService build() {
        return new BookService(new BookRepository(bookDao));
    }
}
