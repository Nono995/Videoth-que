package msi.videotheque.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

// Entité représentant un Acteur
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// Utilisation de l'ID pour gérer les références circulaires JSON (Films <-> Acteurs)
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id", scope = Actor.class)
public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String bio;

    // Côté "esclave" de la relation bidirectionnelle vers Film
    @ManyToMany(mappedBy = "actors")
    private List<Film> films;
}
