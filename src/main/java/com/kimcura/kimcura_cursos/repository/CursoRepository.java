package com.kimcura.kimcura_cursos.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.kimcura.kimcura_cursos.entity.CursoModel;

import jakarta.transaction.Transactional;

@Repository
public interface CursoRepository extends JpaRepository<CursoModel, UUID> {

    @Modifying
    @Transactional
    @Query("SELECT u FROM CursoModel u WHERE u.id = ?1") 
    Optional<CursoModel> getCursoById(UUID id);

}
