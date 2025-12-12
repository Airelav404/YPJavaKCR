public class Cynologist {
    private int cynologistId;
    private String name;
    private String phoneNumber;
    private String qualification;
    private String experience;
    
    public Cynologist(int cynologistId, String name, String phoneNumber, 
                     String qualification, String experience) {
        this.cynologistId = cynologistId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.qualification = qualification;
        this.experience = experience;
    }
    
    // Геттеры
    public int getCynologistId() { return cynologistId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getQualification() { return qualification; }
    public String getExperience() { return experience; }
}