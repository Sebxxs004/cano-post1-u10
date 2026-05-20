package com.ejemplo.test.service;

import com.ejemplo.test.entity.Tarea;
import com.ejemplo.test.repository.TareaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TareaServiceTest {

    @Mock
    private TareaRepository repo;

    @InjectMocks
    private TareaService service;

    @Test
    void crear_conTituloValido_guardaYRetorna() {
        Tarea t = new Tarea();
        t.setTitulo("Estudiar Junit");
        when(repo.save(any(Tarea.class))).thenReturn(t);

        assertThat(service.crear(t).getTitulo()).isEqualTo("Estudiar Junit");
        verify(repo).save(t);
    }

    @Test
    void crear_conTituloVacio_lanzaIllegalArgumentException() {
        Tarea t = new Tarea();
        t.setTitulo(" ");

        assertThrows(IllegalArgumentException.class, () -> service.crear(t));
        verify(repo, never()).save(any(Tarea.class));
    }

    @Test
    void buscarPorId_noExiste_lanzaEntityNotFoundException() {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.buscarPorId(99L));
    }

    @Test
    void buscarPorId_existe_retornaTarea() {
        Tarea t = new Tarea();
        t.setId(1L);
        t.setTitulo("Test");
        when(repo.findById(1L)).thenReturn(Optional.of(t));

        assertThat(service.buscarPorId(1L)).isEqualTo(t);
    }

    @Test
    void completar_existe_marcaComoCompletadaYRetorna() {
        Tarea t = new Tarea();
        t.setId(1L);
        t.setTitulo("Test");
        t.setCompletada(false);
        when(repo.findById(1L)).thenReturn(Optional.of(t));
        when(repo.save(any(Tarea.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Tarea result = service.completar(1L);
        assertThat(result.isCompletada()).isTrue();
        verify(repo).save(t);
    }
}
