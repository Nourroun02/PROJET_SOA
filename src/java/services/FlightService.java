package services;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService
public class FlightService {
    // Connexion à la base de données AIR_DB
    private Connection getConnection() throws SQLException {
        // Remplacez les paramètres de connexion selon votre configuration
        String url = "jdbc:mysql://localhost:3306/AIR_DB";
        String user = "root";
        String password = "root";
        return DriverManager.getConnection(url, user, password);
    }

    @WebMethod
    public List<Vol> getVolsByDest(String destination) {
        List<Vol> vols = new ArrayList<>();
        String sql = "SELECT * FROM VOLS WHERE DESTINATION = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, destination);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Vol vol = new Vol();
                vol.setId(rs.getInt("ID"));
                vol.setDestination(rs.getString("DESTINATION"));
                vol.setDateDepart(rs.getDate("DATE_DEPART"));
                vol.setPrix(rs.getDouble("PRIX"));
                vol.setPlacesDisponibles(rs.getInt("PLACES_DISPONIBLES"));
                vols.add(vol);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vols;
    }

    @WebMethod
    public boolean reserverVol(int idVol) {
        String sql = "UPDATE VOLS SET PLACES_DISPONIBLES = PLACES_DISPONIBLES - 1 WHERE ID = ? AND PLACES_DISPONIBLES > 0";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idVol);
            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}