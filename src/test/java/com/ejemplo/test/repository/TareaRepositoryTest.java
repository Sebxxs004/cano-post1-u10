package com.ejemplo.test.repository;

import com.ejemplo.test.entity.Tarea;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ContextConfiguration;
import com.ejemplo.test.TestApplication;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ContextConfiguration(classes = TestApplication.class)
class TareaRepositoryTest {

    @Autowired
    private TareaRepository repo;

    @Autowired
    private TestEntityManager em;

    @BeforeEach
    void setUp() {
        Tarea t = new Tarea();
        t.setTitulo("Pendiente");
        t.setCompletada(false);
        em.persistAndFlush(t);
    }

    @Test
    void findByCompletada_false_retornaUnaTarea() {
        assertThat(repo.findByCompletada(false))
                .hasSize(1)
                .extracting("titulo")
                .containsExactly("Pendiente");
    }
}
