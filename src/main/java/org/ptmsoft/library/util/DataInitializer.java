package org.ptmsoft.library.util;

import lombok.RequiredArgsConstructor;
import org.ptmsoft.library.model.dao.Author;
import org.ptmsoft.library.repository.AuthorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;

    @Override
    public void run(String... args) throws Exception {
        if (authorRepository.findByFirstNameAndSecondName("Adam", "Mickiewicz").isEmpty()) {
            authorRepository.save(
                    Author.builder()
                            .firstName("Adam")
                            .secondName("Mickiewicz")
                            .build()
            );
        }

        if (authorRepository.findByFirstNameAndSecondName("Henryk", "Sienkiewicz").isEmpty()) {
            authorRepository.save(
                    Author.builder()
                            .firstName("Henryk")
                            .secondName("Sienkiewicz")
                            .build()
            );
        }
    }
}
