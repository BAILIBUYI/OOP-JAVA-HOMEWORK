package com.example.model;

public class Room {
    private String roomId;
    private String campus;
    private String building;
    private String number;

    public Room(String roomId, String campus, String building, String number) {
        this.roomId = roomId;
        this.campus = campus;
        this.building = building;
        this.number = number;
    }

    public String getRoomId() { 
        return roomId; 
    }
    public String getCampus() { 
        return campus; 
    }
    public String getBuilding() { 
        return building; 
    }
    public String getNumber() { 
        return number; 
    }

    @Override
    public String toString() {
        return String.format("{\"roomId\":\"%s\",\"campus\":\"%s\",\"building\":\"%s\",\"number\":\"%s\"}",
                roomId, campus, building, number);
    }
}
