package com.duoc.proyecto_final.repository;

import com.duoc.proyecto_final.dao.ClienteDao;
import com.duoc.proyecto_final.dao.InscripcionDao;
import com.duoc.proyecto_final.exception.ReglaNegocioException;
import com.duoc.proyecto_final.model.Cliente;

import java.util.List;

public class ClienteRepository {

    private final ClienteDao clienteDao;
    private final InscripcionDao inscripcionDao;

    public ClienteRepository(ClienteDao clienteDao, InscripcionDao inscripcionDao) {
        this.clienteDao = clienteDao;
        this.inscripcionDao = inscripcionDao;
    }

    public List<Cliente> listar() {
        return clienteDao.listarTodos();
    }

    public Cliente registrar(Cliente cliente) throws ReglaNegocioException {
        if (clienteDao.buscarPorRut(cliente.getRut()) != null) {
            throw new ReglaNegocioException("Ya existe un cliente con el RUT " + cliente.getRut() + ".");
        }
        clienteDao.insertar(cliente);
        return clienteDao.buscarPorRut(cliente.getRut());
    }

    public void actualizar(Cliente cliente) throws ReglaNegocioException {
        if (clienteDao.buscarPorRut(cliente.getRut()) == null) {
            throw new ReglaNegocioException("El cliente con RUT " + cliente.getRut() + " ya no existe.");
        }
        clienteDao.actualizar(cliente);
    }

    public void eliminar(Cliente cliente) throws ReglaNegocioException {
        int cantidad = inscripcionDao.contarPorCliente(cliente.getIdCliente());
        if (cantidad == 1) {
            throw new ReglaNegocioException("El cliente " + cliente.getNombre()
                    + " tiene 1 inscripción. Elimínala primero para poder eliminar al cliente.");
        }
        if (cantidad > 1) {
            throw new ReglaNegocioException("El cliente " + cliente.getNombre() + " tiene " + cantidad
                    + " inscripciones. Elimínalas primero para poder eliminar al cliente.");
        }
        clienteDao.eliminar(cliente.getIdCliente());
    }
}
