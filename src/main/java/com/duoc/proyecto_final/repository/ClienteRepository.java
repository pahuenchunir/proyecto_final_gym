package com.duoc.proyecto_final.repository;

import com.duoc.proyecto_final.dao.ClienteDao;
import com.duoc.proyecto_final.exception.ReglaNegocioException;
import com.duoc.proyecto_final.model.Cliente;

import java.util.List;

public class ClienteRepository {

    private final ClienteDao clienteDao;

    public ClienteRepository(ClienteDao clienteDao) {
        this.clienteDao = clienteDao;
    }

    public List<Cliente> listar() {
        return clienteDao.listarTodos();
    }

    public Cliente registrar(Cliente cliente) throws ReglaNegocioException {
        if (clienteDao.buscarPorRut(cliente.getRut()) != null) {
            throw new ReglaNegocioException("Ya existe un cliente con el RUT " + cliente.getRut() + ". Selecciónalo en la lista de clientes.");
        }
        clienteDao.insertar(cliente);
        return clienteDao.buscarPorRut(cliente.getRut());
    }
}
