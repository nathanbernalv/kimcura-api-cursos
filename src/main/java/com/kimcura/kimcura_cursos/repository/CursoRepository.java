package com.kimcura.kimcura_cursos.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.kimcura.kimcura_cursos.entity.CursoEntity;

@Repository
public interface CursoRepository extends JpaRepository<CursoEntity, UUID> {

    @Query("SELECT u FROM CursoEntity u WHERE u.id = ?1") 
    CursoEntity getCursoById(UUID id);

}
