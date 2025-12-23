package services;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService
public class HotelService {
    // Connexion à la base de données HOTEL_DB
    private Connection getConnection() throws SQLException {
        // Remplacez les paramètres de connexion selon votre configuration
        String url = "jdbc:mysql://localhost:3306/HOTEL_DB";
        String user = "root";
        String password = "root";
        return DriverManager.getConnection(url, user, password);
    }

    @WebMethod
    public List<Chambre> getHotelsByVille(String ville) {
        List<Chambre> chambres = new ArrayList<>();
        String sql = "SELECT * FROM CHAMBRES WHERE VILLE = ? AND EST_DISPONIBLE = 1";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, ville);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Chambre chambre = new Chambre();
                chambre.setId(rs.getInt("ID"));
                chambre.setNomHotel(rs.getString("NOM_HOTEL"));
                chambre.setVille(rs.getString("VILLE"));
                chambre.setPrixNuit(rs.getDouble("PRIX_NUIT"));
                chambre.setEstDisponible(rs.getBoolean("EST_DISPONIBLE"));
                chambres.add(chambre);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return chambres;
    }

    @WebMethod
    public boolean reserverChambre(int idChambre) {
        String sql = "UPDATE CHAMBRES SET EST_DISPONIBLE = 0 WHERE ID = ? AND EST_DISPONIBLE = 1";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idChambre);
            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}