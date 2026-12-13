package service;

import model.Room;
import java.util.ArrayList;

public class HotelService {
    private ArrayList<Room> rooms = new ArrayList<>();

    public HotelService() {
        // ৫টি সিঙ্গেল
        for (int i = 101; i <= 105; i++) rooms.add(new Room(i, "Single", 2000));
        // ৪টি ডাবল
        for (int i = 201; i <= 204; i++) rooms.add(new Room(i, "Double", 3500));
        // ৩টি সুইট
        for (int i = 301; i <= 303; i++) rooms.add(new Room(i, "Suite", 5000));
        // ২টি রয়েল
        for (int i = 401; i <= 402; i++) rooms.add(new Room(i, "Royal", 10000));
    }

    public ArrayList<Room> getAllRooms() {
        return rooms;
    }

    public boolean bookRoom(int roomNumber, String guestName, String phone, String address) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                if (room.getStatus().equals("Available") || room.getStatus().equals("Reserved")) {
                    room.setStatus("Booked");
                    room.setGuestName(guestName);
                    room.setPhone(phone);
                    room.setAddress(address);
                    return true;
                } else {
                    return false; // Already Booked
                }
            }
        }
        return false;
    }

    public boolean reserveRoom(int roomNumber, String guestName, String phone, String address) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                if (room.getStatus().equals("Available")) {
                    room.setStatus("Reserved");
                    room.setGuestName(guestName);
                    room.setPhone(phone);
                    room.setAddress(address);
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    public boolean checkOutRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && !room.getStatus().equals("Available")) {
                room.setStatus("Available");
                room.setGuestName("");
                room.setPhone("");
                room.setAddress("");
                return true;
            }
        }
        return false;
    }
}