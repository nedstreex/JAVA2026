package com.example.demo.model;

public class Contact {
    private int id;
    private String name;
    private String phone;

    // Пустой конструктор
    public Contact() {}

    // Конструктор с параметрами
    public Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Геттеры и сеттеры
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}