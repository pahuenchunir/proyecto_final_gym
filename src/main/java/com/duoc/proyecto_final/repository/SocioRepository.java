package com.duoc.proyecto_final.repository;

import com.duoc.proyecto_final.dao.SocioDao;
import com.duoc.proyecto_final.exception.ReglaNegocioException;
import com.duoc.proyecto_final.model.Socio;

import java.util.List;

public class SocioRepository {

    private final SocioDao socioDao;

    public SocioRepository(SocioDao socioDao) {
        this.socioDao = socioDao;
    }

    public List<Socio> listar() {
        return socioDao.listarTodos();
    }

    public Socio registrar(Socio socio) throws ReglaNegocioException {
        if (socioDao.buscarPorRut(socio.getRut()) != null) {
            throw new ReglaNegocioException("Ya existe un socio con el RUT " + socio.getRut() + ". Selecciónalo en la lista de socios.");
        }
        socioDao.insertar(socio);
        return socioDao.buscarPorRut(socio.getRut());
    }
}
