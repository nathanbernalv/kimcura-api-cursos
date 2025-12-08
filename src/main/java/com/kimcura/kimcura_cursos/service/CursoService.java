package com.kimcura.kimcura_cursos.service;

import java.util.List;
import java.util.UUID;

import com.kimcura.kimcura_cursos.dto.CursoDTO;

public interface CursoService {

    CursoDTO createCurso(CursoDTO curos);
    CursoDTO getCursoById(UUID id);
    List<CursoDTO> getAllCursos();
    Boolean removeCursoById(UUID id);
    
}
