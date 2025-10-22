package com.example.aplicacion9.models.daos;

import com.example.aplicacion9.models.documents.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CursoRepository extends MongoRepository<Curso, String> {
}
