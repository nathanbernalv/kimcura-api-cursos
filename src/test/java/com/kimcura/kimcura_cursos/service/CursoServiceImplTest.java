package com.kimcura.kimcura_cursos.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.sql.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.EmptyResultDataAccessException;

import com.kimcura.kimcura_cursos.dto.CursoDTO;
import com.kimcura.kimcura_cursos.entity.CursoEntity;
import com.kimcura.kimcura_cursos.repository.CursoRepository;

class CursoServiceImplTest {

    @Mock
    private CursoRepository cursoRepository;

    @InjectMocks
    private CursoServiceImpl cursoService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createCurso_mapsAndSaves() {
        CursoDTO dto = new CursoDTO(null, UUID.randomUUID(), UUID.randomUUID(), "Math", "5", new Date(System.currentTimeMillis()), new Date(System.currentTimeMillis()));
        CursoEntity saved = new CursoEntity();
        saved.setId(UUID.randomUUID());
        saved.setSchoolId(dto.getSchoolId());
        saved.setTeacherId(dto.getTeacherId());
        saved.setName(dto.getName());
        saved.setGradeLevel(dto.getGradeLevel());
        saved.setCreatedAt(dto.getCreatedAt());
        saved.setUpdatedAt(dto.getUpdatedAt());

        when(cursoRepository.save(any(CursoEntity.class))).thenReturn(saved);

        CursoDTO result = cursoService.createCurso(dto);

        assertNotNull(result);
        assertEquals(saved.getId(), result.getId());
        verify(cursoRepository, times(1)).save(any(CursoEntity.class));
    }

    @Test
    void getCursoById_returnsMappedDto() {
        UUID id = UUID.randomUUID();
        CursoEntity e = new CursoEntity();
        e.setId(id);
        e.setName("Science");
        e.setGradeLevel("6");
        when(cursoRepository.getCursoById(id)).thenReturn(e);

        CursoDTO dto = cursoService.getCursoById(id);

        assertNotNull(dto);
        assertEquals(id, dto.getId());
        assertEquals("Science", dto.getName());
    }

    @Test
    void getAllCursos_mapsAll() {
        CursoEntity e1 = new CursoEntity();
        e1.setId(UUID.randomUUID());
        e1.setName("A");
        CursoEntity e2 = new CursoEntity();
        e2.setId(UUID.randomUUID());
        e2.setName("B");
        when(cursoRepository.findAll()).thenReturn(List.of(e1, e2));

        List<CursoDTO> list = cursoService.getAllCursos();

        assertEquals(2, list.size());
        assertTrue(list.stream().anyMatch(d -> d.getName().equals("A")));
    }

    @Test
    void removeCursoById_returnsTrueWhenDeleted() {
        doNothing().when(cursoRepository).deleteById(any(UUID.class));
        boolean res = cursoService.removeCursoById(UUID.randomUUID());
        assertTrue(res);
    }

    @Test
    void removeCursoById_returnsFalseWhenNotFound() {
        doThrow(new EmptyResultDataAccessException(1)).when(cursoRepository).deleteById(any(UUID.class));
        boolean res = cursoService.removeCursoById(UUID.randomUUID());
        assertFalse(res);
    }

    @Test
    void setCurso_savesAndReturnsDto() {
        CursoDTO dto = new CursoDTO(null, UUID.randomUUID(), UUID.randomUUID(), "Geo", "7", new Date(System.currentTimeMillis()), new Date(System.currentTimeMillis()));
        CursoEntity saved = new CursoEntity();
        saved.setId(UUID.randomUUID());
        saved.setName(dto.getName());
        saved.setGradeLevel(dto.getGradeLevel());
        when(cursoRepository.save(any(CursoEntity.class))).thenReturn(saved);

        CursoDTO out = cursoService.setCurso(dto);
        assertNotNull(out);
        assertEquals(saved.getId(), out.getId());
    }
}
