package com.duoc.proyecto_final.repository;

import com.duoc.proyecto_final.dao.InscripcionDao;
import com.duoc.proyecto_final.exception.ReglaNegocioException;
import com.duoc.proyecto_final.model.Cliente;
import com.duoc.proyecto_final.model.Inscripcion;

import java.util.List;

public class InscripcionRepository {

    public static final int LIMITE_POR_CLIENTE = 3;

    private final InscripcionDao inscripcionDao;

    public InscripcionRepository(InscripcionDao inscripcionDao) {
        this.inscripcionDao = inscripcionDao;
    }

    public List<Inscripcion> listar() {
        return inscripcionDao.listarTodos();
    }

    public void registrar(Inscripcion inscripcion) throws ReglaNegocioException {
        if (inscripcionDao.buscarPorCodigo(inscripcion.getCodigo()) != null) {
            throw new ReglaNegocioException("Ya existe una inscripción con el código " + inscripcion.getCodigo() + ". Ingresa otro código.");
        }
        validarLimitePorCliente(inscripcion.getCliente());
        inscripcionDao.insertar(inscripcion);
    }

    public void actualizar(Inscripcion inscripcion) throws ReglaNegocioException {
        Inscripcion anterior = inscripcionDao.buscarPorCodigo(inscripcion.getCodigo());
        if (anterior == null) {
            throw new ReglaNegocioException("La inscripción " + inscripcion.getCodigo() + " ya no existe.");
        }
        if (anterior.getCliente().getIdCliente() != inscripcion.getCliente().getIdCliente()) {
            validarLimitePorCliente(inscripcion.getCliente());
        }
        inscripcionDao.actualizar(inscripcion);
    }

    public void eliminar(Inscripcion inscripcion) {
        inscripcionDao.eliminar(inscripcion.getCodigo());
    }

    private void validarLimitePorCliente(Cliente cliente) throws ReglaNegocioException {
        int cantidad = inscripcionDao.contarPorCliente(cliente.getIdCliente());
        if (cantidad >= LIMITE_POR_CLIENTE) {
            throw new ReglaNegocioException("El cliente " + cliente.getNombre() + " ya tiene " + cantidad
                    + " inscripciones y el máximo permitido es " + LIMITE_POR_CLIENTE + ".");
        }
    }
}
