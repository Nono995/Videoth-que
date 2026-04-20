package msi.videotheque.service;

import msi.videotheque.model.Category;
import msi.videotheque.repository.CategoryRepository;
import msi.videotheque.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository repository;

    @InjectMocks
    private CategoryServiceImpl service;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("find all categories")
    @Test
    public void findAllTest() {
        // GIVEN
        List<Category> categories = new ArrayList<>();
        categories.add(Category.builder().name("Action").build());
        categories.add(Category.builder().name("Drame").build());
        when(repository.findAll()).thenReturn(categories);

        // WHEN
        List<Category> result = service.findAll("");

        // THEN
        assertThat(result.size()).isEqualTo(2);
    }

    @DisplayName("find category by id")
    @Test
    public void findByIdTest() {
        // GIVEN
        Long id = 1L;
        Category category = Category.builder().id(id).name("Action").build();
        when(repository.findById(id)).thenReturn(Optional.of(category));

        // WHEN
        Optional<Category> result = service.findById(id);

        // THEN
        assertThat(result.isPresent()).isTrue();
        assertThat(result.get().getName()).isEqualTo("Action");
    }

    @DisplayName("insert category")
    @Test
    public void insertTest() {
        // GIVEN
        Category category = Category.builder().name("Action").build();
        Category savedCategory = Category.builder().id(1L).name("Action").build();
        when(repository.save(any(Category.class))).thenReturn(savedCategory);

        // WHEN
        Category result = service.insert(category);

        // THEN
        assertThat(result.getId()).isNotNull();
        assertThat(result.getName()).isEqualTo("Action");
    }

    @DisplayName("update category")
    @Test
    public void updateTest() {
        // GIVEN
        Long id = 1L;
        Category category = Category.builder().id(id).name("Updated Category").build();
        when(repository.findById(id)).thenReturn(Optional.of(category));
        when(repository.save(any(Category.class))).thenReturn(category);

        // WHEN
        Category result = service.update(id, category);

        // THEN
        assertThat(result.getName()).isEqualTo("Updated Category");
    }
}
