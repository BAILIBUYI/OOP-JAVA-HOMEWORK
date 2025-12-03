package com.example.model;

public class OwnConsultant extends Consultant {
    private String school;

    public OwnConsultant(String idCard, String name, String phone, String school, String intro) {
        super(idCard, name, phone, intro);
        this.school = school;
    }

    public String getSchool() { 
        return school; 
    }
    public void setSchool(String school) { 
        this.school = school; 
    }

    @Override
    public String getType() { 
        return "Own"; 
    }

    @Override
    public String toString() {
        return String.format("{\"type\":\"%s\",\"idCard\":\"%s\",\"name\":\"%s\",\"phone\":\"%s\",\"school\":\"%s\",\"intro\":\"%s\"}",
                getType(), idCard, name, phone, school, intro);
    }
}
