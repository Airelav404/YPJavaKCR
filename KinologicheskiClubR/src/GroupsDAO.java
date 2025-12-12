import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GroupsDAO {
    public List<Groups> getAllGroups() {
        List<Groups> groupsList = new ArrayList<>();
        String sql = "SELECT g.*, c.Name as cynologist_name " +
                    "FROM groups g " +
                    "LEFT JOIN cynologist c ON g.Cynologist_ID = c.Cynologist_ID";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Groups group = new Groups(
                    rs.getInt("Group_ID"),
                    rs.getString("Group_name"),
                    rs.getString("Training_level"),
                    rs.getString("Cynologist_ID")
                );
                groupsList.add(group);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return groupsList;
    }
}