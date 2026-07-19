package com.example.internedu.models;

public class Internship {

    private String title;
    private String company;
    private String location;

    public Internship(String title, String company, String location) {
        this.title = title;
        this.company = company;
        this.location = location;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }
}