import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable tableDogs, tableBreeds, tableOwners, tableCynologists, tableGroups, tableClasses;
    
    public MainWindow() {
        super("Кинологический клуб - Система управления");
        
        setSize(1400, 900); // Ещё больше!
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Проверяем и заполняем данные если нужно
        Database.checkAndFillData();
        
        // Создаем вкладки
        tabbedPane = new JTabbedPane();
        
        // Создаем таблицы
        tableDogs = new JTable();
        tableBreeds = new JTable();
        tableOwners = new JTable();
        tableCynologists = new JTable();
        tableGroups = new JTable();
        tableClasses = new JTable();
        
        // Добавляем вкладки
        tabbedPane.addTab("Собаки", createTablePanel(tableDogs, "Список собак"));
        tabbedPane.addTab("Породы", createTablePanel(tableBreeds, "Список пород"));
        tabbedPane.addTab("Владельцы", createTablePanel(tableOwners, "Список владельцев"));
        tabbedPane.addTab("Кинологи", createTablePanel(tableCynologists, "Список кинологов"));
        tabbedPane.addTab("Группы", createTablePanel(tableGroups, "Список групп"));
        tabbedPane.addTab("Занятия", createTablePanel(tableClasses, "Расписание занятий"));
        
        // Панель с кнопками
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton fillDataButton = new JButton("Заполнить данные");
        JButton exitButton = new JButton("Выход");
        
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadAllData();
                JOptionPane.showMessageDialog(MainWindow.this, "Данные обновлены!");
            }
        });
        
        fillDataButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Database.insertAllData();
                loadAllData();
                JOptionPane.showMessageDialog(MainWindow.this, "База данных заполнена!");
            }
        });
        
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(fillDataButton);
        buttonPanel.add(exitButton);
        
        // Размещаем компоненты
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Загружаем данные при запуске
        loadAllData();
    }
    
    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        // Настраиваем таблицу для отображения всех строк
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Устанавливаем предпочтительные размеры для отображения всех строк
        table.setPreferredScrollableViewportSize(new Dimension(950, 500));
        
        // Создаем JScrollPane с правильными настройками
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void loadAllData() {
        try {
            System.out.println("Загрузка данных из базы...");
            loadDogs();
            loadBreeds();
            loadOwners();
            loadCynologists();
            loadGroups();
            loadClasses();
            System.out.println("Все данные загружены успешно!");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке данных: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void loadDogs() {
        try {
            DogDAO dogDAO = new DogDAO();
            List<Dog> dogs = dogDAO.getAllDogs();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Кличка");
            model.addColumn("Пол");
            model.addColumn("Дата рождения");
            model.addColumn("Владелец");
            model.addColumn("Порода");
            
            for (Dog dog : dogs) {
                model.addRow(new Object[]{
                    dog.getDogId(),
                    dog.getNickname(),
                    dog.getGenderText(),
                    dog.getBirthDate(),
                    dog.getOwnerName(),
                    dog.getBreedName()
                });
            }
            tableDogs.setModel(model);
            System.out.println("Собаки загружены: " + dogs.size() + " записей");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке собак: " + e.getMessage());
        }
    }
    
    private void loadBreeds() {
        try {
            BreedDAO breedDAO = new BreedDAO();
            List<Breed> breeds = breedDAO.getAllBreeds();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Название породы");
            model.addColumn("Размерная группа");
            model.addColumn("Группа");
            
            for (Breed breed : breeds) {
                model.addRow(new Object[]{
                    breed.getBreedId(),
                    breed.getBreedName(),
                    breed.getSizeGroup(),
                    breed.getGroupName()
                });
            }
            tableBreeds.setModel(model);
            System.out.println("Породы загружены: " + breeds.size() + " записей");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке пород: " + e.getMessage());
        }
    }
    
    private void loadOwners() {
        try {
            OwnerDAO ownerDAO = new OwnerDAO();
            List<Owner> owners = ownerDAO.getAllOwners();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("ФИО");
            model.addColumn("Телефон");
            model.addColumn("Email");
            model.addColumn("Адрес");
            
            for (Owner owner : owners) {
                model.addRow(new Object[]{
                    owner.getOwnerId(),
                    owner.getName(),
                    owner.getPhoneNumber(),
                    owner.getEmail(),
                    owner.getAddress()
                });
            }
            tableOwners.setModel(model);
            System.out.println("Владельцы загружены: " + owners.size() + " записей");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке владельцев: " + e.getMessage());
        }
    }
    
    private void loadCynologists() {
        try {
            CynologistDAO cynologistDAO = new CynologistDAO();
            List<Cynologist> cynologists = cynologistDAO.getAllCynologists();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("ФИО");
            model.addColumn("Телефон");
            model.addColumn("Квалификация");
            model.addColumn("Опыт работы");
            
            for (Cynologist cynologist : cynologists) {
                model.addRow(new Object[]{
                    cynologist.getCynologistId(),
                    cynologist.getName(),
                    cynologist.getPhoneNumber(),
                    cynologist.getQualification(),
                    cynologist.getExperience()
                });
            }
            tableCynologists.setModel(model);
            System.out.println("Кинологи загружены: " + cynologists.size() + " записей");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке кинологов: " + e.getMessage());
        }
    }
    
    private void loadGroups() {
        try {
            GroupsDAO groupsDAO = new GroupsDAO();
            List<Groups> groups = groupsDAO.getAllGroups();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Название группы");
            model.addColumn("Уровень подготовки");
            model.addColumn("Кинолог");
            
            for (Groups group : groups) {
                model.addRow(new Object[]{
                    group.getGroupId(),
                    group.getGroupName(),
                    group.getTrainingLevel(),
                    group.getCynologistName()
                });
            }
            tableGroups.setModel(model);
            System.out.println("Группы загружены: " + groups.size() + " записей");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке групп: " + e.getMessage());
        }
    }
    
    private void loadClasses() {
        try {
            ClasssDAO classesDAO = new ClasssDAO();
            List<Classs> classesList = classesDAO.getAllClasss();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Дата");
            model.addColumn("Время");
            model.addColumn("Цель занятия");
            model.addColumn("Группа");
            
            for (Classs classItem : classesList) {
                model.addRow(new Object[]{
                    classItem.getClassId(),
                    classItem.getDate(),
                    classItem.getTime(),
                    classItem.getAim(),
                    classItem.getGroupName()
                });
            }
            tableClasses.setModel(model);
            System.out.println("Занятия загружены: " + classesList.size() + " записей");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке занятий: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК КИНОЛОГИЧЕСКОГО КЛУБА ===");
        
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
            System.out.println("🚀 Приложение запущено!");
        });
    }
}