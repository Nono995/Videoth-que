package msi.videotheque.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

// Entité représentant une Catégorie (ex: Action, Comédie)
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// Gestion des références circulaires JSON (Films <-> Catégorie)
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id", scope = Category.class)
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false, unique = true)
    private String name;

    // Côté "esclave" de la relation One-to-Many vers Film
    @OneToMany(mappedBy = "category")
    private List<Film> films;
}
