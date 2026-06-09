package com.meditrack.model;

public class Staff {

    private int id;
    private String fullName;
    private String role;
    private String phone;
    private double salary;
    private String joiningDate;

    public Staff() {
    }

    public Staff(int id, String fullName, String role,
                 String phone, double salary,
                 String joiningDate) {

        this.id = id;
        this.fullName = fullName;
        this.role = role;
        this.phone = phone;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(String joiningDate) {
        this.joiningDate = joiningDate;
    }
}