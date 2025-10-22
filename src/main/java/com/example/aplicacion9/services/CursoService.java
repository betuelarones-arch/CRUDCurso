package com.example.aplicacion9.services;

import com.example.aplicacion9.models.documents.Curso;

import java.util.List;

public interface CursoService {
    List<Curso> listar();
    void grabar(Curso curso);
    Curso buscar(String id);
    void eliminar(String id);
}
