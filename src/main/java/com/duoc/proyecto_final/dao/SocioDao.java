package com.duoc.proyecto_final.dao;

import com.duoc.proyecto_final.model.Socio;

import java.util.List;

public interface SocioDao {

    List<Socio> listarTodos();

    Socio buscarPorRut(String rut);

    void insertar(Socio socio);
}
