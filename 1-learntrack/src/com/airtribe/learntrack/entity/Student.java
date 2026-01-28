package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Student extends Person {
    public Student(String firstName, String lastName, String batch, boolean active) {
        int id = IdGenerator.getNextStudentId();

        super(id, firstName, lastName);
        this.id = id;
        this.email = "";
        this.batch = batch;
        this.active = active;
    }
    public Student(String firstName, String lastName, String email, String batch, boolean active) {
        int id = IdGenerator.getNextStudentId();

        super(id, firstName, lastName);
        this.id = id;
        this.email = email;
        this.batch = batch;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    @Override
    public void getDisplayName() {
        System.out.printf("Student name is: %s %s\n", super.getFirstName(), super.getLastName());
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    private Integer id;
    private String email;
    private String batch;
    private boolean active;
}
