package msi.videotheque.service;

import msi.videotheque.model.Film;
import msi.videotheque.repository.FilmRepository;
import msi.videotheque.service.impl.FilmServiceImpl;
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
public class FilmServiceTest {

    @Mock
    private FilmRepository repository;

    @InjectMocks
    private FilmServiceImpl service;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("find all films")
    @Test
    public void findAllTest() {
        // GIVEN
        List<Film> films = new ArrayList<>();
        films.add(Film.builder().title("Titanic").build());
        films.add(Film.builder().title("Inception").build());
        when(repository.findAll()).thenReturn(films);

        // WHEN
        List<Film> result = service.findAll("");

        // THEN
        assertThat(result.size()).isEqualTo(2);
    }

    @DisplayName("find film by id")
    @Test
    public void findByIdTest() {
        // GIVEN
        Long id = 1L;
        Film film = Film.builder().id(id).title("Titanic").build();
        when(repository.findById(id)).thenReturn(Optional.of(film));

        // WHEN
        Optional<Film> result = service.findById(id);

        // THEN
        assertThat(result.isPresent()).isTrue();
        assertThat(result.get().getTitle()).isEqualTo("Titanic");
    }

    @DisplayName("insert film")
    @Test
    public void insertTest() {
        // GIVEN
        Film film = Film.builder().title("Inception").build();
        Film savedFilm = Film.builder().id(1L).title("Inception").build();
        when(repository.save(any(Film.class))).thenReturn(savedFilm);

        // WHEN
        Film result = service.insert(film);

        // THEN
        assertThat(result.getId()).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Inception");
    }

    @DisplayName("update film")
    @Test
    public void updateTest() {
        // GIVEN
        Long id = 1L;
        Film film = Film.builder().id(id).title("Updated Title").build();
        when(repository.findById(id)).thenReturn(Optional.of(film));
        when(repository.save(any(Film.class))).thenReturn(film);

        // WHEN
        Film result = service.update(id, film);

        // THEN
        assertThat(result.getTitle()).isEqualTo("Updated Title");
    }
}
