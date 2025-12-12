import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OwnerDAO {
    public List<Owner> getAllOwners() {
        List<Owner> owners = new ArrayList<>();
        String sql = "SELECT * FROM owner";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Owner owner = new Owner(
                    rs.getInt("Owner_ID"),
                    rs.getString("Name"),
                    rs.getString("Phone_number"),
                    rs.getString("Email"),
                    rs.getString("Adress")
                );
                owners.add(owner);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return owners;
    }
}