package msi.videotheque.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

// Entité représentant un Film
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// @JsonIdentityInfo avec scope évite les conflits d'identité entre classes lors de la désérialisation
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id", scope = Film.class)
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 70, nullable = false, unique = true)
    private String title;
    // releaseYear remplace "year" pour éviter les conflits avec les mots réservés SQL
    private int releaseYear;
    private String description;
    private LocalDate releaseDate;
    private int duration;

    // Relation many-to-one vers Category
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // Relation many-to-many vers Actor
    // On utilise CascadeType.MERGE pour gérer les associations avec des acteurs déjà existants
    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable(
        name = "film_actor",
        joinColumns = @JoinColumn(name = "film_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private List<Actor> actors;
}
