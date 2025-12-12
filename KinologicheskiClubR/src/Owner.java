public class Owner {
    private int ownerId;
    private String name;
    private String phoneNumber;
    private String email;
    private String address;
    
    public Owner(int ownerId, String name, String phoneNumber, String email, String address) {
        this.ownerId = ownerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }
    
    // Геттеры
    public int getOwnerId() { return ownerId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
}