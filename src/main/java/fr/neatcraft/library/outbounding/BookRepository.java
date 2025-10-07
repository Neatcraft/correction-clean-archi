package fr.neatcraft.library.outbounding;

import fr.neatcraft.library.domain.Book;
import fr.neatcraft.library.outbounding.db.BookDao;
import fr.neatcraft.library.outbounding.db.BookEntityBuilder;

public class BookRepository {
    private final BookDao bookDao;

    public BookRepository(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public void insert(Book book) {
        this.bookDao.save(BookEntityBuilder.generate(book.getState()));
    }
}
