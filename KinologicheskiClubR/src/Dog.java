public class Dog {
    private int dogId;
    private String nickname;
    private boolean gender;
    private String birthDate;
    private int ownerId;
    private int breedId;
    private String ownerName;
    private String breedName;
    
    public Dog(int dogId, String nickname, boolean gender, String birthDate, 
               int ownerId, int breedId) {
        this.dogId = dogId;
        this.nickname = nickname;
        this.gender = gender;
        this.birthDate = birthDate;
        this.ownerId = ownerId;
        this.breedId = breedId;
    }
    
    // Конструктор для JOIN
    public Dog(int dogId, String nickname, boolean gender, String birthDate, 
               String ownerName, String breedName) {
        this.dogId = dogId;
        this.nickname = nickname;
        this.gender = gender;
        this.birthDate = birthDate;
        this.ownerName = ownerName;
        this.breedName = breedName;
    }
    
    // Геттеры
    public int getDogId() { return dogId; }
    public String getNickname() { return nickname; }
    public boolean getGender() { return gender; }
    public String getBirthDate() { return birthDate; }
    public int getOwnerId() { return ownerId; }
    public int getBreedId() { return breedId; }
    public String getOwnerName() { return ownerName; }
    public String getBreedName() { return breedName; }
    public String getGenderText() { return gender ? "Мужской" : "Женский"; }
}