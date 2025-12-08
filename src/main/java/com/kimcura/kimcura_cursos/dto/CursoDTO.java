package com.kimcura.kimcura_cursos.dto;

import java.sql.Date;
import java.util.UUID;

public class CursoDTO {

    final UUID id;
    final UUID schoolId;
    final UUID teacherId;
    final String name;
    final String gradeLevel;
    final Date createdAt;
    final Date updatedAt;

    public CursoDTO(UUID id, UUID schoolId, UUID teacherId, String name, String gradeLevel, Date createdAt, Date updatedAt) {
        this.id = id;
        this.schoolId = schoolId;
        this.teacherId = teacherId;
        this.name = name;
        this.gradeLevel = gradeLevel;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public CursoDTO() {
        this.id = null;
        this.schoolId = null;
        this.teacherId = null;
        this.name = null;
        this.gradeLevel = null;
        this.createdAt = null;
        this.updatedAt = null;
    }

    public UUID getId() {
        return id;
    }

    public UUID getSchoolId() {
        return schoolId;
    }

    public UUID getTeacherId() {
        return teacherId;
    }

    public String getName() {
        return name;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }
   
    
    
}
