package msi.videotheque.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import msi.videotheque.model.Category;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class CategoryRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private CategoryRepository repository;

    @DisplayName("find category by name")
    @Test
    public void findByNameContainingIgnoreCaseTest() {
        // GIVEN
        Category action = Category.builder().name("Action").build();
        entityManager.persist(action);
        Category drame = Category.builder().name("Drame").build();
        entityManager.persist(drame);

        // WHEN
        List<Category> result = repository.findByNameContainingIgnoreCase("a");

        // THEN
        assertThat(result.size()).isEqualTo(2); // "Action" and "Drame" contain 'a'
    }
}
