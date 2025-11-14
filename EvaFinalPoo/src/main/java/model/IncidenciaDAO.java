package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncidenciaDAO {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/bd_incidencias?serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    private Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // driver MySQL
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC no encontrado: " + e.getMessage());
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    // LISTAR
    public List<Incidencia> listar() {
        List<Incidencia> lista = new ArrayList<>();
        String sql = "SELECT id, tipo, aula, fecha, estado, descripcion FROM incidencia ORDER BY id";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setId(rs.getInt("id"));
                i.setTipo(rs.getString("tipo"));
                i.setAula(rs.getString("aula"));
                Date d = rs.getDate("fecha");
                i.setFecha(d != null ? d.toString() : "");
                i.setEstado(rs.getString("estado"));
                i.setDescripcion(rs.getString("descripcion"));
                lista.add(i);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // AGREGAR
    public boolean agregar(Incidencia i) {
        String sql = "INSERT INTO incidencia(tipo, aula, fecha, estado, descripcion) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, i.getTipo());
            ps.setString(2, i.getAula());
            if (i.getFecha() == null || i.getFecha().isBlank()) ps.setNull(3, Types.DATE);
            else ps.setDate(3, Date.valueOf(i.getFecha())); // espera "yyyy-MM-dd"
            ps.setString(4, i.getEstado());
            ps.setString(5, i.getDescripcion());
            ps.executeUpdate();
            return true;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Incidencia i) {
        String sql = "UPDATE incidencia SET tipo=?, aula=?, fecha=?, estado=?, descripcion=? WHERE id=?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, i.getTipo());
            ps.setString(2, i.getAula());
            if (i.getFecha() == null || i.getFecha().isBlank()) ps.setNull(3, Types.DATE);
            else ps.setDate(3, Date.valueOf(i.getFecha()));
            ps.setString(4, i.getEstado());
            ps.setString(5, i.getDescripcion());
            ps.setInt(6, i.getId());
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        String sql = "DELETE FROM incidencia WHERE id=?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // OPCIONAL: buscar por id
    public Incidencia findById(int id) {
        String sql = "SELECT id, tipo, aula, fecha, estado, descripcion FROM incidencia WHERE id=?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Incidencia i = new Incidencia();
                    i.setId(rs.getInt("id"));
                    i.setTipo(rs.getString("tipo"));
                    i.setAula(rs.getString("aula"));
                    Date d = rs.getDate("fecha");
                    i.setFecha(d != null ? d.toString() : "");
                    i.setEstado(rs.getString("estado"));
                    i.setDescripcion(rs.getString("descripcion"));
                    return i;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public List<Incidencia> listarPendientes() {
        List<Incidencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM incidencia WHERE estado = 'Pendiente'";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getString("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error listar pendientes: " + e.getMessage());
        }
        return lista;
    }

    public List<Incidencia> listarPorAula(String aula) {
        List<Incidencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM incidencia WHERE aula = ?";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, aula);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getString("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error listar por aula: " + e.getMessage());
        }
        return lista;
    }

}
