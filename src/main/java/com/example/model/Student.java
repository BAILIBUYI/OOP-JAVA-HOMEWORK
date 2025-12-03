package com.example.model;

import java.time.LocalDate;

public class Student {
    private String stuId;
    private String name;
    private String gender;
    private String college;
    private String phone;
    private LocalDate birthday;

    public Student(String stuId, String name, String gender, String college, String phone, LocalDate birthday) {
        this.stuId = stuId;
        this.name = name;
        this.gender = gender;
        this.college = college;
        this.phone = phone;
        this.birthday = birthday;
    }

    public String getStuId() { 
        return stuId; 
    }
    public String getName() { 
        return name; 
    }
    public String getGender() { 
        return gender; 
    }
    public String getCollege() { 
        return college; 
    }
    public String getPhone() { 
        return phone; 
    }
    public LocalDate getBirthday() { 
        return birthday; 
    }

    @Override
    public String toString() {
        return String.format("{\"stuId\":\"%s\",\"name\":\"%s\",\"gender\":\"%s\",\"college\":\"%s\",\"phone\":\"%s\",\"birthday\":\"%s\"}",
                stuId, name, gender, college, phone, birthday.toString());
    }
}
