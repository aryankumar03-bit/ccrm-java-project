package edu.ccrm.domain;

import java.time.LocalDate; 

public class Student extends Person {
    private int id;
    private String regNo;
    private LocalDate enrollmentDate; 

    public Student(int id, String regNo, String fullName, String email) {
        super(fullName, email); 
        this.id = id;
        this.regNo = regNo;
        this.enrollmentDate = LocalDate.now();
    }

    @Override 
    public String getProfile() {
        return "Student Profile:\n  ID: " + id + "\n  RegNo: " + regNo + "\n  Name: " + getFullName();
    }

    @Override 
    public String toString() {
        return "Student [regNo=" + regNo + ", fullName=" + getFullName() + "]";
    }


    public int getId() { return id; }
    public String getRegNo() { return regNo; }
}