import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DogDAO {
	public List<Dog> getAllDogs() {
	    List<Dog> dogs = new ArrayList<>();
	    String sql = "SELECT d.*, o.Name as owner_name, b.Breed_name " +
	                "FROM dog d " +
	                "LEFT JOIN owner o ON d.Owner_ID = o.Owner_ID " +
	                "LEFT JOIN breed b ON d.Breed_ID = b.Breed_ID " +
	                "ORDER BY d.Dog_ID"; // Добавил сортировку
	    
	    try (Connection conn = Database.getConnection();
	         Statement stmt = conn.createStatement();
	         ResultSet rs = stmt.executeQuery(sql)) {
	        
	        System.out.println("SQL запрос для собак: " + sql);
	        int count = 0;
	        
	        while (rs.next()) {
	            count++;
	            Dog dog = new Dog(
	                rs.getInt("Dog_ID"),
	                rs.getString("Nickname"),
	                rs.getBoolean("Gender"),
	                rs.getString("Birth_date"),
	                rs.getString("owner_name"),
	                rs.getString("Breed_name")
	            );
	            dogs.add(dog);
	            System.out.println("Собака " + count + ": " + dog.getNickname());
	        }
	        System.out.println("Всего загружено собак: " + count);
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dogs;
	}}