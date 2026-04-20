package msi.videotheque.service;

import msi.videotheque.model.Actor;
import msi.videotheque.repository.ActorRepository;
import msi.videotheque.service.impl.ActorServiceImpl;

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
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ActorServiceTest {

    @Mock
    ActorRepository repository;

    @InjectMocks
    ActorServiceImpl service;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("find all actors")
    @Test
    public void findAllTest() {
        //GIVEN
        List<Actor> inputActors = new ArrayList<>();
        inputActors.add(new Actor());
        inputActors.get(0).setName("Leonardo");
        inputActors.add(new Actor());
        inputActors.get(1).setName("Brad");
        when(repository.findAll()).thenReturn(inputActors);
        when(repository.findByNameContainingIgnoreCase("r")).thenReturn(
        		inputActors.stream()
        			.filter(e -> e.getName().contains("r"))
        			.collect(Collectors.toList())
        	);

        //WHEN
        List<Actor> outputActors = service.findAll("");

        //THEN
        assertThat(outputActors.size()).isEqualTo(2);
        
        //WHEN
        outputActors = service.findAll("r");

        //THEN
        assertThat(outputActors.size()).isEqualTo(2);
    }

    @DisplayName("find actor by id")
    @Test
    public void findByIdTest() {

        //GIVEN
        Long idActor = 1L;
        Optional<Actor> inputActor = Optional.of(new Actor());
        inputActor.get().setName("Leonardo");
        inputActor.get().setId(idActor);
        when(repository.findById(idActor)).thenReturn(inputActor);

        //WHEN
        Optional<Actor> outputActor = service.findById(idActor);
        Actor actor = outputActor.get();

        //THEN
        assertThat(actor.getId()).isEqualTo(idActor);
        assertThat(actor.getName()).isEqualTo("Leonardo");
    }

    @DisplayName("insert actor")
    @Test
    public void insertTest() {

        //GIVEN
        Long idActor = 1L;
        Actor inputActor = new Actor();
        inputActor.setName("Leonardo");
        Actor outputActor = new Actor();
        outputActor.setName("Leonardo");
        outputActor.setId(idActor);
        when(repository.save(inputActor)).thenReturn(outputActor);

        //WHEN
        outputActor = service.insert(inputActor);

        //THEN
        assertThat(outputActor.getId()).isEqualTo(idActor);
        assertThat(outputActor.getName()).isEqualTo("Leonardo");

    }

    @DisplayName("update actor")
    @Test
    public void updateTest() {

        //GIVEN
        Long idActor = 1L;
        Actor actor = new Actor();
        actor.setName("Leonardo DiCaprio");
        actor.setId(idActor);
        when(repository.findById(idActor)).thenReturn(Optional.of(actor));
        when(repository.save(actor)).thenReturn(actor);

        //WHEN
        Actor outputActor = service.update(idActor, actor);

        //THEN
        assertThat(outputActor.getId()).isEqualTo(idActor);
        assertThat(outputActor.getName()).isEqualTo("Leonardo DiCaprio");

    }

}

