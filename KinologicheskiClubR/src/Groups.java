public class Groups {
    private int groupId;
    private String groupName;
    private String trainingLevel;
    private int cynologistId;
    private String cynologistName; // для JOIN
    
    public Groups(int groupId, String groupName, String trainingLevel, int cynologistId) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.trainingLevel = trainingLevel;
        this.cynologistId = cynologistId;
    }
    
    // Конструктор для JOIN
    public Groups(int groupId, String groupName, String trainingLevel, String cynologistName) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.trainingLevel = trainingLevel;
        this.cynologistName = cynologistName;
    }
    
    // Геттеры
    public int getGroupId() { return groupId; }
    public String getGroupName() { return groupName; }
    public String getTrainingLevel() { return trainingLevel; }
    public int getCynologistId() { return cynologistId; }
    public String getCynologistName() { return cynologistName; }
}