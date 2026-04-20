package msi.videotheque.controller;

import msi.videotheque.model.Actor;
import msi.videotheque.service.ActorService;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = ActorController.class)
public class ActorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ActorService service;

    @DisplayName("Actor list")
    @Test
    public void getAllActorsTest() throws Exception {
        mockMvc.perform(get("/api/actors"))
                .andExpect(status().isOk());
    }

    @DisplayName("get one actor")
    @Test
    public void getActorByIdTest() throws Exception {

        Long idActor = 1L;
        Optional<Actor> actor = Optional.of(new Actor());
        actor.get().setName("Leonardo");
        actor.get().setId(idActor);
        when(service.findById(idActor)).thenReturn(actor);

        mockMvc.perform(get("/api/actors/{id}", idActor))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Leonardo"));
    }

    @DisplayName("Add actor")
    @Test
    public void createActorTest() throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        Actor actorIn = new Actor();
        actorIn.setName("New Actor");
        String json = mapper.writeValueAsString(actorIn);

        Actor actorOut = new Actor();
        actorOut.setName("New Actor");
        actorOut.setId(1L);
        when(service.insert(any(Actor.class))).thenReturn(actorOut);

        mockMvc.perform(post("/api/actors")
                                .content(json)
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("New Actor"));
    }

    @DisplayName("Update actor")
    @Test
    public void updateActorTest() throws Exception {

        Long idActor = 1L;
        Actor actor = new Actor();
        actor.setName("Updated Actor");
        actor.setId(idActor);
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(actor);

        when(service.update(anyLong(), any(Actor.class))).thenReturn(actor);

        mockMvc.perform(put("/api/actors/{id}", idActor)
                .content(json)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Actor"));
    }

    @DisplayName("Delete actor")
    @Test
    public void deleteActorTest() throws Exception {

        Long idActor = 1L;
        Optional<Actor> actor = Optional.of(new Actor());
        actor.get().setId(idActor);
        when(service.findById(idActor)).thenReturn(actor);
        doNothing().when(service).delete(idActor);

        mockMvc.perform(delete("/api/actors/{id}", idActor))
                .andExpect(status().isNoContent());
    }

}

