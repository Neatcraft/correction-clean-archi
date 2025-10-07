package fr.neatcraft.library.outbounding.db;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookDao extends JpaRepository<BookEntity, Integer> {
}
