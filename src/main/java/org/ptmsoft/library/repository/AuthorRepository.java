package org.ptmsoft.library.repository;

import org.ptmsoft.library.model.dao.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByFirstNameAndSecondName(String firstName, String secondName);
}
