package fr.neatcraft.library.unit.stub;

import fr.neatcraft.library.outbounding.db.BookDao;
import fr.neatcraft.library.outbounding.db.BookEntity;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class BookDaoStub implements BookDao {
    public List<BookEntity> books;

    public BookDaoStub() {
        books = new ArrayList<>();
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends BookEntity> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends BookEntity> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<BookEntity> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Integer> integers) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public BookEntity getOne(Integer integer) {
        return null;
    }

    @Override
    public BookEntity getById(Integer integer) {
        return null;
    }

    @Override
    public BookEntity getReferenceById(Integer integer) {
        return null;
    }

    @Override
    public <S extends BookEntity> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends BookEntity> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends BookEntity> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends BookEntity> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends BookEntity> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends BookEntity> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends BookEntity, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends BookEntity> S save(S entity) {
        this.books.add(entity);

        return entity;
    }

    @Override
    public <S extends BookEntity> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<BookEntity> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Integer integer) {
        return false;
    }

    @Override
    public List<BookEntity> findAll() {
        return List.of();
    }

    @Override
    public List<BookEntity> findAllById(Iterable<Integer> integers) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Integer integer) {

    }

    @Override
    public void delete(BookEntity entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Integer> integers) {

    }

    @Override
    public void deleteAll(Iterable<? extends BookEntity> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<BookEntity> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<BookEntity> findAll(Pageable pageable) {
        return null;
    }
}
