package com.example.internedu.models;

public class Application {

    private int id;
    private String jobTitle;
    private String company;
    private String location;
    private String applicantName;
    private String applicantEmail;
    private String applicantMobile;
    private String status;

    public Application(int id,
                       String jobTitle,
                       String company,
                       String location,
                       String applicantName,
                       String applicantEmail,
                       String applicantMobile,
                       String status) {

        this.id = id;
        this.jobTitle = jobTitle;
        this.company = company;
        this.location = location;
        this.applicantName = applicantName;
        this.applicantEmail = applicantEmail;
        this.applicantMobile = applicantMobile;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getApplicantEmail() {
        return applicantEmail;
    }

    public String getApplicantMobile() {
        return applicantMobile;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}