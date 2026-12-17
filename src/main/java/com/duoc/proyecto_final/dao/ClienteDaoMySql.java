package com.duoc.proyecto_final.dao;

import com.duoc.proyecto_final.database.DatabaseConnection;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaoMySql implements ClienteDao {

    private static final String SELECT_CLIENTE =
            "SELECT c.id_cliente, c.rut, c.nombre, c.telefono, COUNT(i.codigo) AS cantidad_inscripciones "
                    + "FROM cliente c "
                    + "LEFT JOIN inscripcion i ON c.id_cliente = i.id_cliente ";

    private static final String AGRUPAR_CLIENTE = " GROUP BY c.id_cliente, c.rut, c.nombre, c.telefono";

    @Override
    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = SELECT_CLIENTE + AGRUPAR_CLIENTE + " ORDER BY c.nombre";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudieron listar los clientes.", e);
        }
        return clientes;
    }

    @Override
    public Cliente buscarPorRut(String rut) {
        String sql = SELECT_CLIENTE + "WHERE c.rut = ?" + AGRUPAR_CLIENTE;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudo buscar el cliente con RUT " + rut + ".", e);
        }
        return null;
    }

    @Override
    public void insertar(Cliente cliente) {
        String sql = "INSERT INTO cliente(rut, nombre, telefono) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new DataAccessException("No se registró el cliente con RUT " + cliente.getRut() + ".");
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudo registrar el cliente.", e);
        }
    }

    @Override
    public void actualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre = ?, telefono = ? WHERE id_cliente = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setInt(3, cliente.getIdCliente());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new DataAccessException("No se actualizó el cliente con RUT " + cliente.getRut() + ".");
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudo actualizar el cliente.", e);
        }
    }

    @Override
    public void eliminar(int idCliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new DataAccessException("No se eliminó el cliente: ya no existe.");
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudo eliminar el cliente.", e);
        }
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
                rs.getInt("id_cliente"),
                rs.getString("rut"),
                rs.getString("nombre"),
                rs.getString("telefono")
        );
        cliente.setCantidadInscripciones(rs.getInt("cantidad_inscripciones"));
        return cliente;
    }
}
