package com.duoc.proyecto_final.dao;

import com.duoc.proyecto_final.model.Cliente;

import java.util.List;

public interface ClienteDao {

    List<Cliente> listarTodos();

    Cliente buscarPorRut(String rut);

    void insertar(Cliente cliente);

    void actualizar(Cliente cliente);

    void eliminar(int idCliente);
}
