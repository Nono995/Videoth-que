package msi.videotheque.controller;

import lombok.RequiredArgsConstructor;
import msi.videotheque.model.Film;
import msi.videotheque.service.FilmService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// Contrôleur REST pour la gestion des films
@RestController
@RequestMapping("/api/films")
@RequiredArgsConstructor
public class FilmController {
    private final FilmService filmService;

    // Récupère la liste de tous les films (optionnellement filtrée par titre via 'search')
    @GetMapping
    public ResponseEntity<List<Film>> getFilms(@RequestParam(required = false) String search) {
        List<Film> films = filmService.findAll(search != null ? search : "");
        return ResponseEntity.ok(films);
    }

    // Récupère un film spécifique par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Film> getFilmById(@PathVariable Long id) {
        Optional<Film> filmOpt = filmService.findById(id);
        return filmOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Crée un nouveau film
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Film createFilm(@RequestBody Film film) {
        return filmService.insert(film);
    }

    // Met à jour un film existant
    @PutMapping("/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable Long id, @RequestBody Film film) {
        Film updated = filmService.update(id, film);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Supprime un film par son ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFilm(@PathVariable Long id) {
        Optional<Film> filmOpt = filmService.findById(id);
        if (filmOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        filmService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
