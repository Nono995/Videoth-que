package msi.videotheque.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import msi.videotheque.model.Film;
import msi.videotheque.service.FilmService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = FilmController.class)
public class FilmControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FilmService service;

    @DisplayName("Film list")
    @Test
    public void getAllFilmsTest() throws Exception {
        mockMvc.perform(get("/api/films"))
                .andExpect(status().isOk());
    }

    @DisplayName("get one film")
    @Test
    public void getFilmByIdTest() throws Exception {
        Long id = 1L;
        Film film = Film.builder().id(id).title("Titanic").build();
        when(service.findById(id)).thenReturn(Optional.of(film));

        mockMvc.perform(get("/api/films/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Titanic"));
    }

    @DisplayName("Add film")
    @Test
    public void createFilmTest() throws Exception {
        Film filmIn = Film.builder().title("Inception").releaseYear(2010).build();
        Film filmOut = Film.builder().id(1L).title("Inception").releaseYear(2010).build();
        when(service.insert(any(Film.class))).thenReturn(filmOut);

        ObjectMapper mapper = new ObjectMapper();
        mapper.setSerializationInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL);
        mapper.findAndRegisterModules(); // Support for LocalDate
        String json = mapper.writeValueAsString(filmIn);

        mockMvc.perform(post("/api/films")
                                .content(json)
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Inception"));
    }

    @DisplayName("Update film")
    @Test
    public void updateFilmTest() throws Exception {
        Long id = 1L;
        Film film = Film.builder().id(id).title("Updated Title").build();
        when(service.update(anyLong(), any(Film.class))).thenReturn(film);

        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
        String json = mapper.writeValueAsString(film);

        mockMvc.perform(put("/api/films/{id}", id)
                                .content(json)
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Title"));
    }

    @DisplayName("Delete film")
    @Test
    public void deleteFilmTest() throws Exception {
        Long id = 1L;
        when(service.findById(id)).thenReturn(Optional.of(Film.builder().id(id).build()));

        mockMvc.perform(delete("/api/films/{id}", id))
                .andExpect(status().isNoContent());
    }
}
