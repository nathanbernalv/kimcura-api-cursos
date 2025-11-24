package com.kimcura.kimcura_cursos.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.kimcura.kimcura_cursos.mdel.CursoModel;

public interface CursoService {

    CursoModel createUsuario(CursoModel usuario);
    Optional<CursoModel> getUsuarioById(UUID id);
    List<CursoModel> getAllUsuarios();
    Boolean removeUsuarioById(UUID id);
    CursoModel duplicateUsuarioById(UUID id);
    
}
