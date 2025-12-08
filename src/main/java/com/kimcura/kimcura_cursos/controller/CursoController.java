package com.kimcura.kimcura_cursos.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kimcura.kimcura_cursos.dto.CursoDTO;
import com.kimcura.kimcura_cursos.service.CursoService;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<CursoDTO> getAllCursoModel() {
        return cursoService.getAllCursos();
    }
    
    @GetMapping("{id}")
    public CursoDTO getCursoById(@PathVariable UUID id) {
        return cursoService.getCursoById(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> removeCursoModel(@PathVariable UUID id) {
        return cursoService.removeCursoById(id) ? ResponseEntity.ok().build() : ResponseEntity.status(404).build();
    }
  
    @PutMapping
    public CursoDTO setCurso(@RequestBody CursoDTO curso) {
        return cursoService.createCurso(curso);
    }

}
