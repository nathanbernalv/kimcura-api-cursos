package com.kimcura.kimcura_cursos.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kimcura.kimcura_cursos.mdel.CursoModel;
import com.kimcura.kimcura_cursos.repository.CursoRepository;
import com.kimcura.kimcura_cursos.service.CursoService;

@RestController
@RequestMapping("/cursos")
public class CursoCurso {

    private CursoService cursoService;

    public CursoCurso(CursoService cursoService, CursoRepository cursoRepository) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<CursoModel> getAllCursoModel() {
        return cursoService.getAllCursos();
    }
    
    @GetMapping("{id}")
    public Optional<CursoModel> getCursoById(@PathVariable UUID id) {
        return cursoService.getCursoById(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity.BodyBuilder removeCursoModel(@PathVariable UUID id) {   
        return cursoService.removeCursoById(id) ? ResponseEntity.ok(): ResponseEntity.status(404);
    }
  
    @PutMapping("duplicate/{id}")
    public CursoModel duplicateCursoById(@PathVariable UUID id) {
        return cursoService.duplicateCursoById(id);
    }

    @PutMapping
    public CursoModel setCurso(@RequestBody CursoModel curso) {
        return cursoService.createCurso(curso);
    }

}
