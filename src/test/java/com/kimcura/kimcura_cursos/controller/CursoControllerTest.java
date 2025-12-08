package com.kimcura.kimcura_cursos.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.sql.Date;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.kimcura.kimcura_cursos.dto.CursoDTO;
import com.kimcura.kimcura_cursos.service.CursoService;

@WebMvcTest(controllers = CursoController.class)
class CursoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @MockBean
    private CursoService cursoService;

    @Test
    void getAll_returnsList() throws Exception {
        CursoDTO a = new CursoDTO(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), "X", "1", new Date(System.currentTimeMillis()), new Date(System.currentTimeMillis()));
        when(cursoService.getAllCursos()).thenReturn(List.of(a));

        mockMvc.perform(get("/cursos").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].name").value("X"));
    }

    @Test
    void getById_returnsDto() throws Exception {
        UUID id = UUID.randomUUID();
        CursoDTO d = new CursoDTO(id, UUID.randomUUID(), UUID.randomUUID(), "Y", "2", new Date(System.currentTimeMillis()), new Date(System.currentTimeMillis()));
        when(cursoService.getCursoById(id)).thenReturn(d);

        mockMvc.perform(get("/cursos/" + id.toString()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(id.toString()))
            .andExpect(jsonPath("$.name").value("Y"));
    }

    @Test
    void delete_returnsOkOrNotFound() throws Exception {
        UUID id = UUID.randomUUID();
        when(cursoService.removeCursoById(id)).thenReturn(true);
        mockMvc.perform(delete("/cursos/" + id.toString()))
            .andExpect(status().isOk());

        when(cursoService.removeCursoById(id)).thenReturn(false);
        mockMvc.perform(delete("/cursos/" + id.toString()))
            .andExpect(status().isNotFound());
    }

    @Test
    void put_createsCurso() throws Exception {
        CursoDTO in = new CursoDTO(null, UUID.randomUUID(), UUID.randomUUID(), "Z", "3", new Date(System.currentTimeMillis()), new Date(System.currentTimeMillis()));
        CursoDTO out = new CursoDTO(UUID.randomUUID(), in.getSchoolId(), in.getTeacherId(), in.getName(), in.getGradeLevel(), in.getCreatedAt(), in.getUpdatedAt());
        when(cursoService.createCurso(any(CursoDTO.class))).thenReturn(out);

        mockMvc.perform(put("/cursos").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(in)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Z"));
    }
}
