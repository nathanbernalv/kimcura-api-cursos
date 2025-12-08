package com.kimcura.kimcura_cursos.service;

import java.util.List;
import java.util.UUID;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.kimcura.kimcura_cursos.dto.CursoDTO;
import com.kimcura.kimcura_cursos.entity.CursoEntity;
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
    public CursoDTO createCurso(CursoDTO cursoDTO) {
        CursoEntity cursoEntity = new CursoEntity();
        cursoEntity.setSchoolId(cursoDTO.getSchoolId());
        cursoEntity.setTeacherId(cursoDTO.getTeacherId());
        cursoEntity.setName(cursoDTO.getName());
        cursoEntity.setGradeLevel(cursoDTO.getGradeLevel());
        cursoEntity.setCreatedAt(cursoDTO.getCreatedAt());
        cursoEntity.setUpdatedAt(cursoDTO.getUpdatedAt());
        
        CursoEntity saved = cursoRepository.save(cursoEntity);
        return new CursoDTO(
            saved.getId(),
            saved.getSchoolId(),
            saved.getTeacherId(),
            saved.getName(),
            saved.getGradeLevel(),
            saved.getCreatedAt(),
            saved.getUpdatedAt()
        );
    }

    @Override
    public CursoDTO getCursoById(UUID id) {
        CursoEntity cursoEntity = cursoRepository.getCursoById(id);
        CursoDTO cursoDTO = new CursoDTO(
            cursoEntity.getId(),
            cursoEntity.getSchoolId(),
            cursoEntity.getTeacherId(),
            cursoEntity.getName(),
            cursoEntity.getGradeLevel(),
            cursoEntity.getCreatedAt(),
            cursoEntity.getUpdatedAt()
        );
        return cursoDTO;
    }

    @Override
    public List<CursoDTO> getAllCursos() {
        List<CursoEntity> entidades = cursoRepository.findAll();
        return entidades.stream()
            .map(entity -> new CursoDTO(
                entity.getId(),
                entity.getSchoolId(),
                entity.getTeacherId(),
                entity.getName(),
                entity.getGradeLevel(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
            ))
            .toList();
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
  
    public CursoDTO setCurso(CursoDTO cursoDTO) {
        CursoEntity cursoEntity = new CursoEntity();
        cursoEntity.setSchoolId(cursoDTO.getSchoolId());
        cursoEntity.setTeacherId(cursoDTO.getTeacherId());
        cursoEntity.setName(cursoDTO.getName());
        cursoEntity.setGradeLevel(cursoDTO.getGradeLevel());
        cursoEntity.setCreatedAt(cursoDTO.getCreatedAt());
        cursoEntity.setUpdatedAt(cursoDTO.getUpdatedAt());
        
        CursoEntity saved = cursoRepository.save(cursoEntity);
        return new CursoDTO(
            saved.getId(),
            saved.getSchoolId(),
            saved.getTeacherId(),
            saved.getName(),
            saved.getGradeLevel(),
            saved.getCreatedAt(),
            saved.getUpdatedAt()
        );
    }
    
    
}
