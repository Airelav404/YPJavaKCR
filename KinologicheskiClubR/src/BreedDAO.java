import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BreedDAO {
    public List<Breed> getAllBreeds() {
        List<Breed> breeds = new ArrayList<>();
        String sql = "SELECT b.*, g.Group_name " +
                    "FROM breed b " +
                    "LEFT JOIN groups g ON b.Group_ID = g.Group_ID";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Breed breed = new Breed(
                    rs.getInt("Breed_ID"),
                    rs.getString("Breed_name"),
                    rs.getString("Size_group"),
                    rs.getString("Group_ID")
                );
                breeds.add(breed);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return breeds;
    }
}