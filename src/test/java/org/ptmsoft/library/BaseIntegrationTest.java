package org.ptmsoft.library;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.charset.StandardCharsets;


@Import(TestcontainersConfiguration.class)
@AutoConfigureMockMvc
@Transactional
@SpringBootTest
public abstract class BaseIntegrationTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    private ResourceLoader resourceLoader;

    /**
     * Loads a file from test resources as a String using Spring's ResourceLoader.
     *
     * @param path path relative to classpath, e.g. "classpath:data/book.json"
     *             or just "data/book.json" (classpath: is optional)
     * @return file content as String
     */
    protected String loadResourceAsString(String path) {
        try {
            Resource resource = resourceLoader.getResource(
                    path.startsWith("classpath:") ? path : "classpath:" + path
            );
            return new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load resource: " + path, e);
        }
    }

}
