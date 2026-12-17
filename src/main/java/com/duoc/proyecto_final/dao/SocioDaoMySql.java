package com.duoc.proyecto_final.dao;

import com.duoc.proyecto_final.database.DatabaseConnection;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.model.Socio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SocioDaoMySql implements SocioDao {

    @Override
    public List<Socio> listarTodos() {
        List<Socio> socios = new ArrayList<>();
        String sql = "SELECT id_socio, rut, nombre, telefono FROM socio ORDER BY nombre";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                socios.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudieron listar los socios.", e);
        }
        return socios;
    }

    @Override
    public Socio buscarPorRut(String rut) {
        String sql = "SELECT id_socio, rut, nombre, telefono FROM socio WHERE rut = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudo buscar el socio con RUT " + rut + ".", e);
        }
        return null;
    }

    @Override
    public void insertar(Socio socio) {
        String sql = "INSERT INTO socio(rut, nombre, telefono) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, socio.getRut());
            ps.setString(2, socio.getNombre());
            ps.setString(3, socio.getTelefono());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new DataAccessException("No se registró el socio con RUT " + socio.getRut() + ".");
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudo registrar el socio.", e);
        }
    }

    private Socio mapear(ResultSet rs) throws SQLException {
        return new Socio(
                rs.getInt("id_socio"),
                rs.getString("rut"),
                rs.getString("nombre"),
                rs.getString("telefono")
        );
    }
}
