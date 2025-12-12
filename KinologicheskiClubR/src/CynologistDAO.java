import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CynologistDAO {
    public List<Cynologist> getAllCynologists() {
        List<Cynologist> cynologists = new ArrayList<>();
        String sql = "SELECT * FROM cynologist";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Cynologist cynologist = new Cynologist(
                    rs.getInt("Cynologist_ID"),
                    rs.getString("Name"),
                    rs.getString("Phone_number"),
                    rs.getString("Qualification"),
                    rs.getString("Experience")
                );
                cynologists.add(cynologist);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cynologists;
    }
}