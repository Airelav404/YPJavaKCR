import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClasssDAO {
    public List<Classs> getAllClasss() {
        List<Classs> classesList = new ArrayList<>();
        String sql = "SELECT c.*, g.Group_name " +
                    "FROM classes c " +
                    "LEFT JOIN groups g ON c.Group_ID = g.Group_ID";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Classs classItem = new Classs(
                    rs.getInt("Class_ID"),
                    rs.getString("Date"),
                    rs.getString("Time"),
                    rs.getString("Aim"),
                    rs.getString("Group_ID")
                );
                classesList.add(classItem);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return classesList;
    }
}