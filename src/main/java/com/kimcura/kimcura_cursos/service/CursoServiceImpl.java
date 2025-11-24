package com.kimcura.kimcura_cursos.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.kimcura.kimcura_cursos.mdel.CursoModel;
import com.kimcura.kimcura_cursos.repository.CursoRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    public CursoServiceImpl(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Override
    public CursoModel createCurso(CursoModel curso) {
        return cursoRepository.save(curso);
    }

    @Override
    public Optional<CursoModel> getCursoById(UUID id) {
        return cursoRepository.getCursoById(id);
    }

    @Override
    public List<CursoModel> getAllCursos() {
        return cursoRepository.findAll();
    }

    @Override
    public Boolean removeCursoById(UUID id) {
        try {
            cursoRepository.deleteById(id);
            return true;
        } catch (EmptyResultDataAccessException e) {
            return false;
        }
    }   
  
    public CursoModel setCurso(CursoModel usuario) {
        return cursoRepository.save(usuario);
    }
    
    
}
