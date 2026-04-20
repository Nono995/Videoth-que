package msi.videotheque.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import msi.videotheque.model.Film;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class FilmRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private FilmRepository repository;

    @DisplayName("find film by title")
    @Test
    public void findByTitleContainingIgnoreCaseTest() {
        // GIVEN
        Film titanic = Film.builder().title("Titanic").releaseYear(1997).build();
        entityManager.persist(titanic);
        Film inception = Film.builder().title("Inception").releaseYear(2010).build();
        entityManager.persist(inception);

        // WHEN
        List<Film> result = repository.findByTitleContainingIgnoreCase("ti");

        // THEN
        assertThat(result.size()).isEqualTo(2); // "Titanic" and "Inception" contain 'ti'
    }
}
