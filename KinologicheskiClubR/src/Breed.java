public class Breed {
    private int breedId;
    private String breedName;
    private String sizeGroup;
    private int groupId;
    private String groupName; // для JOIN
    
    public Breed(int breedId, String breedName, String sizeGroup, int groupId) {
        this.breedId = breedId;
        this.breedName = breedName;
        this.sizeGroup = sizeGroup;
        this.groupId = groupId;
    }
    
    // Конструктор для JOIN
    public Breed(int breedId, String breedName, String sizeGroup, String groupName) {
        this.breedId = breedId;
        this.breedName = breedName;
        this.sizeGroup = sizeGroup;
        this.groupName = groupName;
    }
    
    // Геттеры
    public int getBreedId() { return breedId; }
    public String getBreedName() { return breedName; }
    public String getSizeGroup() { return sizeGroup; }
    public int getGroupId() { return groupId; }
    public String getGroupName() { return groupName; }
}