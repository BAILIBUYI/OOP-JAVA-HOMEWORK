package com.example.model;

public class CompanyConsultant extends Consultant {
    private String company;

    public CompanyConsultant(String idCard, String name, String phone, String company, String intro) {
        super(idCard, name, phone, intro);  // 调用父类的构造方法
        this.company = company;
    }

    public String getCompany() {
        return company; 
    }
    public void setCompany(String company) { 
        this.company = company; 
    }

    @Override
    public String getType() { 
        return "Company"; 
    }// 获取咨询师类型

    @Override
    public String toString() {
        return String.format("{\"type\":\"%s\",\"idCard\":\"%s\",\"name\":\"%s\",\"phone\":\"%s\",\"company\":\"%s\",\"intro\":\"%s\"}",
                getType(), idCard, name, phone, company, intro);
    }
}
