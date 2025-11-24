package com.kimcura.kimcura_cursos.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.kimcura.kimcura_cursos.mdel.CursoModel;

public interface CursoService {

    CursoModel createCurso(CursoModel curos);
    Optional<CursoModel> getCursoById(UUID id);
    List<CursoModel> getAllCursos();
    Boolean removeCursoById(UUID id);
    
}
