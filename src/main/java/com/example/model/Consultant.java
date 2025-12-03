package com.example.model;

public abstract class Consultant {
    protected String idCard;
    protected String name;
    protected String phone;
    protected String intro;

    public Consultant(String idCard, String name, String phone, String intro) {
        this.idCard = idCard;
        this.name = name;
        this.phone = phone;
        this.intro = intro;
    }

    public String getIdCard() { 
        return idCard; 
    }
    public String getName() { 
        return name; 
    }
    public String getPhone() { 
        return phone; 
    }
    public String getIntro() { 
        return intro; 
    }

    public void setPhone(String phone) { 
        this.phone = phone; 
    }
    public void setIntro(String intro) { 
        this.intro = intro; 
    }

    public abstract String getType();

    @Override
    public String toString() {
        return String.format("{\"type\":\"%s\",\"idCard\":\"%s\",\"name\":\"%s\",\"phone\":\"%s\",\"intro\":\"%s\"}",
                getType(), idCard, name, phone, intro);
    }
}
