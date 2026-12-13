package model;

public class Room {
    private int roomNumber;
    private String roomType;
    private double price;
    private String status; // Available, Booked, Reserved
    private String guestName;
    private String phone;
    private String address;

    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.status = "Available"; // ডিফল্ট স্ট্যাটাস
        this.guestName = "";
        this.phone = "";
        this.address = "";
    }

    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPrice() { return price; }
    public String getStatus() { return status; }
    public String getGuestName() { return guestName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    public void setStatus(String status) { this.status = status; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
}