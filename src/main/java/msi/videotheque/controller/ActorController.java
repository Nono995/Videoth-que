package msi.videotheque.controller;

import lombok.RequiredArgsConstructor;
import msi.videotheque.model.Actor;
import msi.videotheque.service.ActorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// Contrôleur REST pour la gestion des acteurs
@RestController
@RequestMapping("/api/actors")
@RequiredArgsConstructor
public class ActorController {
    private final ActorService actorService;

    // Récupère la liste de tous les acteurs (optionnellement filtrée par nom via 'search')
    @GetMapping
    public ResponseEntity<List<Actor>> getActors(@RequestParam(required = false) String search) {
        List<Actor> actors = actorService.findAll(search != null ? search : "");
        return ResponseEntity.ok(actors);
    }

    // Récupère un acteur spécifique par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Actor> getActorById(@PathVariable Long id) {
        Optional<Actor> actorOpt = actorService.findById(id);
        return actorOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Crée un nouvel acteur
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actor createActor(@RequestBody Actor actor) {
        return actorService.insert(actor);
    }

    // Met à jour un acteur existant
    @PutMapping("/{id}")
    public ResponseEntity<Actor> updateActor(@PathVariable Long id, @RequestBody Actor actor) {
        Actor updated = actorService.update(id, actor);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Supprime un acteur par son ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActor(@PathVariable Long id) {
        Optional<Actor> actorOpt = actorService.findById(id);
        if (actorOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        actorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
