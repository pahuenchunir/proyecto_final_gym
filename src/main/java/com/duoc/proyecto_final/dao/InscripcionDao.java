package com.duoc.proyecto_final.dao;

import com.duoc.proyecto_final.model.Inscripcion;

import java.util.List;

public interface InscripcionDao {

    List<Inscripcion> listarTodos();

    Inscripcion buscarPorCodigo(String codigo);

    int contarPorCliente(int idCliente);

    void insertar(Inscripcion inscripcion);

    void actualizar(Inscripcion inscripcion);

    void eliminar(String codigo);
}
