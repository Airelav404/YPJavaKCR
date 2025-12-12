public class Classs {
    private int classId;
    private String date;
    private String time;
    private String aim;
    private int groupId;
    private String groupName; // для JOIN
    
    public Classs(int classId, String date, String time, String aim, int groupId) {
        this.classId = classId;
        this.date = date;
        this.time = time;
        this.aim = aim;
        this.groupId = groupId;
    }
    
    // Конструктор для JOIN
    public Classs(int classId, String date, String time, String aim, String groupName) {
        this.classId = classId;
        this.date = date;
        this.time = time;
        this.aim = aim;
        this.groupName = groupName;
    }
    
    // Геттеры
    public int getClassId() { return classId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getAim() { return aim; }
    public int getGroupId() { return groupId; }
    public String getGroupName() { return groupName; }
}