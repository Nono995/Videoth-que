package msi.videotheque.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import msi.videotheque.model.Category;
import msi.videotheque.service.CategoryService;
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

@WebMvcTest(controllers = CategoryController.class)
public class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryService service;

    @DisplayName("Category list")
    @Test
    public void getAllCategoriesTest() throws Exception {
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk());
    }

    @DisplayName("get one category")
    @Test
    public void getCategoryByIdTest() throws Exception {
        Long id = 1L;
        Category category = Category.builder().id(id).name("Action").build();
        when(service.findById(id)).thenReturn(Optional.of(category));

        mockMvc.perform(get("/api/categories/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Action"));
    }

    @DisplayName("Add category")
    @Test
    public void createCategoryTest() throws Exception {
        Category categoryIn = Category.builder().name("Horreur").build();
        Category categoryOut = Category.builder().id(1L).name("Horreur").build();
        when(service.insert(any(Category.class))).thenReturn(categoryOut);

        ObjectMapper mapper = new ObjectMapper();
        mapper.setSerializationInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL);
        String json = mapper.writeValueAsString(categoryIn);

        mockMvc.perform(post("/api/categories")
                                .content(json)
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Horreur"));
    }

    @DisplayName("Update category")
    @Test
    public void updateCategoryTest() throws Exception {
        Long id = 1L;
        Category category = Category.builder().id(id).name("Updated Category").build();
        when(service.update(anyLong(), any(Category.class))).thenReturn(category);

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(category);

        mockMvc.perform(put("/api/categories/{id}", id)
                                .content(json)
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Category"));
    }

    @DisplayName("Delete category")
    @Test
    public void deleteCategoryTest() throws Exception {
        Long id = 1L;
        when(service.findById(id)).thenReturn(Optional.of(Category.builder().id(id).build()));

        mockMvc.perform(delete("/api/categories/{id}", id))
                .andExpect(status().isNoContent());
    }
}
