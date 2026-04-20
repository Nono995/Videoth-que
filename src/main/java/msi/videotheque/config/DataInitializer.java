package msi.videotheque.config;

import lombok.RequiredArgsConstructor;
import msi.videotheque.model.Actor;
import msi.videotheque.model.Category;
import msi.videotheque.model.Film;
import msi.videotheque.service.ActorService;
import msi.videotheque.service.CategoryService;
import msi.videotheque.service.FilmService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

//@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryService categoryService;
    private final ActorService actorService;
    private final FilmService filmService;

    // Cette méthode s'exécute au démarrage de l'application pour peupler la base de données H2
    @Override
    public void run(String... args) {
        // Création des catégories
        // Important : on récupère l'instance retournée par insert() pour avoir l'ID généré
        Category action = Category.builder()
            .name("Action")
            .build();
        action = categoryService.insert(action);

        Category sciFi = Category.builder()
            .name("Science-Fiction")
            .build();
        sciFi = categoryService.insert(sciFi);

        // Création des acteurs
        Actor keanu = Actor.builder()
            .name("Keanu Reeves")
            .bio("Acteur canadien connu pour Matrix.")
            .build();
        keanu = actorService.insert(keanu);

        Actor laurence = Actor.builder()
            .name("Laurence Fishburne")
            .bio("Acteur américain connu pour Matrix.")
            .build();
        laurence = actorService.insert(laurence);

        // Création d'un film associé aux entités précédentes
        Film matrix = Film.builder()
            .title("The Matrix")
            .releaseYear(1999)
            .description("Un pirate informatique découvre que sa réalité est une simulation.")
            .releaseDate(LocalDate.of(1999, 3, 31))
            .duration(136)
            .category(sciFi)
            .actors(List.of(keanu, laurence))
            .build();
        filmService.insert(matrix);

        System.out.println("Données de test initialisées !");
    }
}

