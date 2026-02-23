import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitaMedicaRepository {

    // CREATE - Insertar una nueva visita
    public void crear(VisitaMedica visita) {
        String sql = "INSERT INTO VisitaMedica (nomPacient, nomMetge, data, diagnostic) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexioDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, visita.getNomPacient());
            pstmt.setString(2, visita.getNomMetge());
            // Convertimos LocalDate de Java a Date de SQL
            pstmt.setDate(3, java.sql.Date.valueOf(visita.getData()));
            pstmt.setString(4, visita.getDiagnostic());
            
            pstmt.executeUpdate();
            System.out.println("Visita médica guardada correctamente.");
            
        } catch (SQLException e) {
            System.err.println("Error al crear la visita: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // READ - Obtener todas las visitas
    public List<VisitaMedica> obtenirTotes() {
        List<VisitaMedica> visites = new ArrayList<>();
        String sql = "SELECT * FROM VisitaMedica";
        
        try (Connection conn = ConexioDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                VisitaMedica v = new VisitaMedica(
                    rs.getInt("IdVisita"),
                    rs.getString("nomPacient"),
                    rs.getString("nomMetge"),
                    rs.getDate("data").toLocalDate(), // Convertimos Date de SQL a LocalDate
                    rs.getString("diagnostic")
                );
                visites.add(v);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener las visitas: " + e.getMessage());
            e.printStackTrace();
        }
        return visites;
    }

    // READ - Obtener una visita por ID
    public VisitaMedica obtenirPerID(int id) {
        String sql = "SELECT * FROM VisitaMedica WHERE IdVisita = ?";
        
        try (Connection conn = ConexioDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                return new VisitaMedica(
                    rs.getInt("IdVisita"),
                    rs.getString("nomPacient"),
                    rs.getString("nomMetge"),
                    rs.getDate("data").toLocalDate(),
                    rs.getString("diagnostic")
                );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener la visita: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE - Actualizar una visita
    public void actualitzar(VisitaMedica visita) {
        String sql = "UPDATE VisitaMedica SET nomPacient = ?, nomMetge = ?, data = ?, diagnostic = ? WHERE IdVisita = ?";
        
        try (Connection conn = ConexioDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, visita.getNomPacient());
            pstmt.setString(2, visita.getNomMetge());
            pstmt.setDate(3, java.sql.Date.valueOf(visita.getData()));
            pstmt.setString(4, visita.getDiagnostic());
            pstmt.setInt(5, visita.getIdVisita());
            
            int filasActualizadas = pstmt.executeUpdate();
            if (filasActualizadas > 0) {
                System.out.println("Visita actualizada correctamente.");
            } else {
                System.out.println("No se encontró la visita con ID: " + visita.getIdVisita());
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar la visita: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // DELETE - Eliminar una visita
    public void eliminar(int id) {
        String sql = "DELETE FROM VisitaMedica WHERE IdVisita = ?";
        
        try (Connection conn = ConexioDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int filasEliminadas = pstmt.executeUpdate();
            
            if (filasEliminadas > 0) {
                System.out.println("Visita eliminada correctamente.");
            } else {
                System.out.println("No se encontró la visita con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error al eliminar la visita: " + e.getMessage());
            e.printStackTrace();
        }
    }
}