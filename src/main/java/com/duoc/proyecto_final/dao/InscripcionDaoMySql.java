package com.duoc.proyecto_final.dao;

import com.duoc.proyecto_final.database.DatabaseConnection;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.model.ClaseGrupal;
import com.duoc.proyecto_final.model.Inscripcion;
import com.duoc.proyecto_final.model.Musculacion;
import com.duoc.proyecto_final.model.Personalizado;
import com.duoc.proyecto_final.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDaoMySql implements InscripcionDao {

    private static final String SELECT_INSCRIPCION =
            "SELECT i.codigo, i.meses, i.estado, s.id_cliente, s.rut, s.nombre, s.telefono, "
                    + "m.horario, m.dias_semana, c.disciplina, c.clases_semana, p.nivel, p.sesiones_semana "
                    + "FROM inscripcion i "
                    + "INNER JOIN cliente s ON i.id_cliente = s.id_cliente "
                    + "LEFT JOIN musculacion m ON i.codigo = m.codigo "
                    + "LEFT JOIN clase_grupal c ON i.codigo = c.codigo "
                    + "LEFT JOIN personalizado p ON i.codigo = p.codigo";

    @Override
    public List<Inscripcion> listarTodos() {
        List<Inscripcion> inscripciones = new ArrayList<>();
        String sql = SELECT_INSCRIPCION + " ORDER BY i.codigo";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                inscripciones.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudieron listar las inscripciones.", e);
        }
        return inscripciones;
    }

    @Override
    public Inscripcion buscarPorCodigo(String codigo) {
        String sql = SELECT_INSCRIPCION + " WHERE i.codigo = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudo buscar la inscripción " + codigo + ".", e);
        }
        return null;
    }

    @Override
    public int contarPorCliente(int idCliente) {
        String sql = "SELECT COUNT(*) AS cantidad FROM inscripcion WHERE id_cliente = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("cantidad");
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("No se pudieron contar las inscripciones del cliente.", e);
        }
        return 0;
    }

    @Override
    public void insertar(Inscripcion inscripcion) {
        String sql = "INSERT INTO inscripcion(codigo, id_cliente, meses, estado) VALUES (?, ?, ?, ?)";
        Connection con = null;

        try {
            con = DatabaseConnection.getConnection();
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, inscripcion.getCodigo());
                ps.setInt(2, inscripcion.getCliente().getIdCliente());
                ps.setInt(3, inscripcion.getMeses());
                ps.setString(4, inscripcion.getEstado());
                verificarFilas(ps.executeUpdate(), inscripcion.getCodigo());
            }
            insertarDatosPropios(con, inscripcion);
            con.commit();
        } catch (SQLException e) {
            deshacer(con);
            throw new DataAccessException("No se pudo registrar la inscripción " + inscripcion.getCodigo() + ".", e);
        } finally {
            DatabaseConnection.cerrarConexion(con);
        }
    }

    @Override
    public void actualizar(Inscripcion inscripcion) {
        String sql = "UPDATE inscripcion SET id_cliente = ?, meses = ?, estado = ? WHERE codigo = ?";
        Connection con = null;

        try {
            con = DatabaseConnection.getConnection();
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, inscripcion.getCliente().getIdCliente());
                ps.setInt(2, inscripcion.getMeses());
                ps.setString(3, inscripcion.getEstado());
                ps.setString(4, inscripcion.getCodigo());
                verificarFilas(ps.executeUpdate(), inscripcion.getCodigo());
            }
            actualizarDatosPropios(con, inscripcion);
            con.commit();
        } catch (SQLException e) {
            deshacer(con);
            throw new DataAccessException("No se pudo actualizar la inscripción " + inscripcion.getCodigo() + ".", e);
        } finally {
            DatabaseConnection.cerrarConexion(con);
        }
    }

    @Override
    public void eliminar(String codigo) {
        String[] sqlSubtablas = {
                "DELETE FROM musculacion WHERE codigo = ?",
                "DELETE FROM clase_grupal WHERE codigo = ?",
                "DELETE FROM personalizado WHERE codigo = ?"
        };
        String sql = "DELETE FROM inscripcion WHERE codigo = ?";
        Connection con = null;

        try {
            con = DatabaseConnection.getConnection();
            con.setAutoCommit(false);
            for (String sqlSubtabla : sqlSubtablas) {
                try (PreparedStatement ps = con.prepareStatement(sqlSubtabla)) {
                    ps.setString(1, codigo);
                    ps.executeUpdate();
                }
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, codigo);
                verificarFilas(ps.executeUpdate(), codigo);
            }
            con.commit();
        } catch (SQLException e) {
            deshacer(con);
            throw new DataAccessException("No se pudo eliminar la inscripción " + codigo + ".", e);
        } finally {
            DatabaseConnection.cerrarConexion(con);
        }
    }

    private void insertarDatosPropios(Connection con, Inscripcion inscripcion) throws SQLException {
        String sql;
        String texto;
        int numero;

        if (inscripcion instanceof Musculacion) {
            Musculacion musculacion = (Musculacion) inscripcion;
            sql = "INSERT INTO musculacion(horario, dias_semana, codigo) VALUES (?, ?, ?)";
            texto = musculacion.getHorario();
            numero = musculacion.getDiasSemana();
        } else if (inscripcion instanceof ClaseGrupal) {
            ClaseGrupal claseGrupal = (ClaseGrupal) inscripcion;
            sql = "INSERT INTO clase_grupal(disciplina, clases_semana, codigo) VALUES (?, ?, ?)";
            texto = claseGrupal.getDisciplina();
            numero = claseGrupal.getClasesSemana();
        } else {
            Personalizado personalizado = (Personalizado) inscripcion;
            sql = "INSERT INTO personalizado(nivel, sesiones_semana, codigo) VALUES (?, ?, ?)";
            texto = personalizado.getNivel();
            numero = personalizado.getSesionesSemana();
        }
        ejecutarDatosPropios(con, sql, texto, numero, inscripcion.getCodigo());
    }

    private void actualizarDatosPropios(Connection con, Inscripcion inscripcion) throws SQLException {
        String sql;
        String texto;
        int numero;

        if (inscripcion instanceof Musculacion) {
            Musculacion musculacion = (Musculacion) inscripcion;
            sql = "UPDATE musculacion SET horario = ?, dias_semana = ? WHERE codigo = ?";
            texto = musculacion.getHorario();
            numero = musculacion.getDiasSemana();
        } else if (inscripcion instanceof ClaseGrupal) {
            ClaseGrupal claseGrupal = (ClaseGrupal) inscripcion;
            sql = "UPDATE clase_grupal SET disciplina = ?, clases_semana = ? WHERE codigo = ?";
            texto = claseGrupal.getDisciplina();
            numero = claseGrupal.getClasesSemana();
        } else {
            Personalizado personalizado = (Personalizado) inscripcion;
            sql = "UPDATE personalizado SET nivel = ?, sesiones_semana = ? WHERE codigo = ?";
            texto = personalizado.getNivel();
            numero = personalizado.getSesionesSemana();
        }
        ejecutarDatosPropios(con, sql, texto, numero, inscripcion.getCodigo());
    }

    private void ejecutarDatosPropios(Connection con, String sql, String texto, int numero, String codigo) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, texto);
            ps.setInt(2, numero);
            ps.setString(3, codigo);
            verificarFilas(ps.executeUpdate(), codigo);
        }
    }

    private void verificarFilas(int filas, String codigo) throws SQLException {
        if (filas == 0) {
            throw new SQLException("La operación no afectó filas de la inscripción " + codigo + ".");
        }
    }

    private void deshacer(Connection con) {
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException e) {
                System.out.println("No se pudo deshacer la transacción: " + e.getMessage());
            }
        }
    }

    private Inscripcion mapear(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
                rs.getInt("id_cliente"),
                rs.getString("rut"),
                rs.getString("nombre"),
                rs.getString("telefono")
        );
        String codigo = rs.getString("codigo");
        int meses = rs.getInt("meses");
        String estado = rs.getString("estado");

        if (rs.getString("horario") != null) {
            return new Musculacion(codigo, cliente, meses, estado, rs.getString("horario"), rs.getInt("dias_semana"));
        }
        if (rs.getString("disciplina") != null) {
            return new ClaseGrupal(codigo, cliente, meses, estado, rs.getString("disciplina"), rs.getInt("clases_semana"));
        }
        return new Personalizado(codigo, cliente, meses, estado, rs.getString("nivel"), rs.getInt("sesiones_semana"));
    }
}
