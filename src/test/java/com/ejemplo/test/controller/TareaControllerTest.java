package com.ejemplo.test.controller;

import com.ejemplo.test.entity.Tarea;
import com.ejemplo.test.service.TareaService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.ContextConfiguration;
import com.ejemplo.test.TestApplication;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(TareaController.class)
@ContextConfiguration(classes = TestApplication.class)
class TareaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TareaService service;

    @Test
    void get_tareaExiste_retorna200() throws Exception {
        Tarea t = new Tarea();
        t.setId(1L);
        t.setTitulo("Test");
        when(service.buscarPorId(1L)).thenReturn(t);

        mockMvc.perform(get("/api/tareas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Test"));
    }

    @Test
    void get_noExiste_retorna404() throws Exception {
        when(service.buscarPorId(99L)).thenThrow(new EntityNotFoundException("no encontrada"));

        mockMvc.perform(get("/api/tareas/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void crear_conTituloValido_retorna201() throws Exception {
        Tarea t = new Tarea();
        t.setId(1L);
        t.setTitulo("Nueva Tarea");
        when(service.crear(any(Tarea.class))).thenReturn(t);

        mockMvc.perform(post("/api/tareas")
                .contentType("application/json")
                .content("{\"titulo\":\"Nueva Tarea\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titulo").value("Nueva Tarea"));
    }

    @Test
    void completar_existe_retorna200() throws Exception {
        Tarea t = new Tarea();
        t.setId(1L);
        t.setTitulo("Test");
        t.setCompletada(true);
        when(service.completar(1L)).thenReturn(t);

        mockMvc.perform(put("/api/tareas/1/completar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.completada").value(true));
    }
}
