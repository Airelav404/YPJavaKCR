import java.sql.*;

public class Database {
    private static final String BASE_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "kinologicheski_club_r";
    private static final String URL = BASE_URL + DB_NAME;
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public static void insertAllData() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            System.out.println("Добавляем данные в таблицы...");
            
            // Очищаем таблицы (удаляем старые данные)
            String[] tables = {"classes", "dog", "breed", "owner", "groups", "cynologist"};
            for (String table : tables) {
                try {
                    stmt.execute("DELETE FROM " + table);
                    stmt.execute("ALTER TABLE " + table + " AUTO_INCREMENT = 1");
                } catch (SQLException e) {
                    // Таблицы могут не существовать, это нормально
                }
            }
            
            // 1. Кинологи (7 записей как у тебя)
            String cynologists = "INSERT INTO cynologist (Cynologist_ID, Name, Phone_number, Qualification, Experience) VALUES " +
                "(1, 'Иванов Алексей Петрович', '79161111111', 'Старший кинолог', '10 лет')," +
                "(2, 'Петрова Мария Сергеевна', '79162222222', 'Кинолог-дрессировщик', '7 лет')," +
                "(3, 'Сидоров Владимир Козлов', '79163333333', 'Спортивный кинолог', '5 лет')," +
                "(4, 'Козлова Елена Николаевна', '79164444444', 'Кинолог-инструктор', '8 лет')," +
                "(5, 'Новиков Дмитрий Михайлович', '79165555555', 'Младший кинолог', '3 года')," +
                "(6, 'Федоров Сергей Иванович', '79166666666', 'Кинолог-эксперт', '12 лет')," +
                "(7, 'Морозова Ольга Леонидовна', '79167777777', 'Кинолог-зоопсихолог', '6 лет')";
            stmt.executeUpdate(cynologists);
            System.out.println("✅ Добавлено 7 кинологов");
            
            // 2. Группы (7 записей)
            String groups = "INSERT INTO `groups` (Group_ID, Group_name, Training_level, Cynologist_ID) VALUES " +
                "(1, 'Охотничьи', 'Продвинутый', 1)," +
                "(2, 'Терьеры', 'Начальный', 2)," +
                "(3, 'Рабочие', 'Средний', 3)," +
                "(4, 'Декоративные', 'Начальный', 4)," +
                "(5, 'Комнатные', 'Базовый', 5)," +
                "(6, 'Служебные', 'Продвинутый', 6)," +
                "(7, 'Северные', 'Средний', 7)";
            stmt.executeUpdate(groups);
            System.out.println("✅ Добавлено 7 групп");
            
            // 3. Породы (10 записей)
            String breeds = "INSERT INTO breed (Breed_ID, Breed_name, Size_group, Group_ID) VALUES " +
                "(1, 'Лабрадор', 'Крупная', 3)," +
                "(2, 'Немецкая овчарка', 'Крупная', 6)," +
                "(3, 'Такса', 'Малая', 1)," +
                "(4, 'Джек Рассел', 'Малая', 2)," +
                "(5, 'Йоркширский терьер', 'Миниатюрная', 4)," +
                "(6, 'Чихуахуа', 'Миниатюрная', 5)," +
                "(7, 'Французский бульдог', 'Средняя', 4)," +
                "(8, 'Пудель', 'Средняя', 4)," +
                "(9, 'Померанский шпиц', 'Миниатюрная', 4)," +
                "(10, 'Сибирский хаски', 'Крупная', 7)";
            stmt.executeUpdate(breeds);
            System.out.println("✅ Добавлено 10 пород");
            
            // 4. Владельцы (10 записей)
            String owners = "INSERT INTO owner (Owner_ID, Name, Phone_number, Email, Adress) VALUES " +
                "(1, 'Иван Петров', '79161234567', 'Ivan@mail.ru', 'Москва, ул. Ленина, 1')," +
                "(2, 'Мария Сидорова', '79167654321', 'maria@mail.ru', 'Москва, ул. Пушкина, 15')," +
                "(3, 'Алексей Козлов', '79169998877', 'alex@mail.ru', 'Москва, пр. Мира, 25')," +
                "(4, 'Елена Новикова', '79165554433', 'elena@mail.ru', 'Москва, ул. Гагарина, 10')," +
                "(5, 'Дмитрий Волков', '79162223344', 'dmitry@mail.ru', 'Москва, ул. Садовая, 5')," +
                "(6, 'Анна Смирнова', '79163334455', 'anna@mail.ru', 'Москва, ул. Лесная, 20')," +
                "(7, 'Сергей Попов', '79164445566', 'sergey@mail.ru', 'Москва, ул. Центральная, 30')," +
                "(8, 'Ольга Кузнецова', '79167778899', 'olga@mail.ru', 'Москва, ул. Школьная, 8')," +
                "(9, 'Павел Морозов', '79168889900', 'pavel@mail.ru', 'Москва, ул. Молодежная, 12')," +
                "(10, 'Наталья Зайцева', '79161112233', 'natalia@mail.ru', 'Москва, ул. Парковая, 18')";
            stmt.executeUpdate(owners);
            System.out.println("✅ Добавлено 10 владельцев");
            
            // 5. Собаки (10 записей)
            String dogs = "INSERT INTO dog (Dog_ID, Nickname, Gender, Birth_date, Owner_ID, Breed_ID) VALUES " +
                "(1, 'Барсик', 1, '2020-05-15', 1, 1)," +
                "(2, 'Люси', 0, '2021-03-20', 2, 2)," +
                "(3, 'Рекс', 1, '2019-11-10', 3, 3)," +
                "(4, 'Джесси', 0, '2022-01-05', 4, 4)," +
                "(5, 'Чарли', 1, '2020-07-30', 5, 5)," +
                "(6, 'Молли', 0, '2021-09-12', 6, 6)," +
                "(7, 'Барон', 1, '2018-12-25', 7, 7)," +
                "(8, 'Зоя', 0, '2022-02-14', 8, 8)," +
                "(9, 'Граф', 1, '2019-06-18', 9, 9)," +
                "(10, 'Милка', 0, '2021-04-22', 10, 10)";
            stmt.executeUpdate(dogs);
            System.out.println("✅ Добавлено 10 собак");
            
            // 6. Занятия (7 записей)
            String classes = "INSERT INTO classes (Class_ID, Date, Time, Aim, Group_ID) VALUES " +
                "(1, '2024-01-15', '10:00:00', 'Общая дрессировка', 1)," +
                "(2, '2024-01-15', '11:30:00', 'Работа с апортировкой', 2)," +
                "(3, '2024-01-16', '09:00:00', 'ОКД основы', 3)," +
                "(4, '2024-01-16', '14:00:00', 'Социализация', 4)," +
                "(5, '2024-01-17', '10:30:00', 'Командная работа', 5)," +
                "(6, '2024-01-17', '16:00:00', 'Защитная служба', 6)," +
                "(7, '2024-01-18', '11:00:00', 'Бел в упряжке', 7)";
            stmt.executeUpdate(classes);
            System.out.println("✅ Добавлено 7 занятий");
            
            System.out.println("🎉 Все данные добавлены!");
            
        } catch (SQLException e) {
            System.out.println("❌ Ошибка при добавлении данных: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public static void checkAndFillData() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Проверяем, есть ли данные
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM dog");
            if (rs.next() && rs.getInt("count") == 0) {
                System.out.println("База данных пустая, добавляем данные...");
                insertAllData();
            } else {
                System.out.println("В базе уже есть данные, пропускаем добавление");
            }
            
        } catch (SQLException e) {
            System.out.println("Ошибка при проверке данных: " + e.getMessage());
        }
    }
}
