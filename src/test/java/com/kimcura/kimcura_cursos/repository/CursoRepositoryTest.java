package com.kimcura.kimcura_cursos.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Date;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.kimcura.kimcura_cursos.entity.CursoEntity;

@DataJpaTest
class CursoRepositoryTest {

    @Autowired
    private CursoRepository cursoRepository;

    @Test
    void saveAndFind_work() {
        CursoEntity e = new CursoEntity();
        e.setName("RepoTest");
        e.setGradeLevel("10");
        e.setCreatedAt(new Date(System.currentTimeMillis()));
        e.setUpdatedAt(new Date(System.currentTimeMillis()));

        CursoEntity saved = cursoRepository.save(e);
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();

        var all = cursoRepository.findAll();
        assertThat(all).isNotEmpty();

        CursoEntity got = cursoRepository.getCursoById(saved.getId());
        assertThat(got).isNotNull();
        assertThat(got.getName()).isEqualTo("RepoTest");
    }
}
