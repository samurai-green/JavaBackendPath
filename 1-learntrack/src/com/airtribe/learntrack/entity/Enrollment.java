package com.airtribe.learntrack.entity;

public class Enrollment {
    public enum Status {
        ACTIVE,
        COMPLETED,
        CANCELLED
    }

    public Enrollment(Student student, Course course, String enrollmentDate, Status status) {
        this.studentId = student.getId();
        this.courseId = course.getId();
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Integer getStudent() {
        return studentId;
    }

    public Integer getCourse() {
        return courseId;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public Status getStatus() {
        return status;
    }

    private Integer studentId;
    private Integer courseId;
    private String enrollmentDate;
    private Status status;
}
