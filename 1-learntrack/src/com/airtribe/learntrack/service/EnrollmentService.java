package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    public void enrollStudent(int studentId, int courseId, String date) throws EntityNotFoundException {
        CourseService cs = new CourseService();
        StudentService ss = new StudentService();
        Course course = cs.searchById(courseId);
        Student student = ss.searchById(studentId);

        enrollments.add(new Enrollment(student, course, date, Enrollment.Status.ACTIVE));
    }

    public void viewEnrollments() {
        int id = 0;
        for (Enrollment e : enrollments) {
            System.out.printf("%d\t%s\t%s\n", id++, e.getStudent(), e.getCourse());
        }
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("\n\n");
    }

    public void viewEnrollments(int studentId) throws EntityNotFoundException {
        CourseService cs = new CourseService();

        for (Enrollment e : enrollments) {
            if (e.getStudent() == studentId) {
                int courseId = e.getCourse();
                Course c = cs.searchById(courseId);
                String enrollmentStatus;

                if (e.getStatus() == Enrollment.Status.ACTIVE) {
                    enrollmentStatus = "active";
                } else if (e.getStatus() == Enrollment.Status.COMPLETED) {
                    enrollmentStatus = "completed";
                } else {
                    enrollmentStatus = "cancelled";
                }

                System.out.printf("%s\t%s\t%s\n", c.getCourseName(), e.getEnrollmentDate(), enrollmentStatus);
            }
        }
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("\n\n");
    }

    public void setEnrollmentStatus(int enrollmentId, String status) throws EntityNotFoundException {
        try {
            Enrollment e = enrollments.get(enrollmentId);

            status = status.trim().toLowerCase();
            if (status.equals("active")) {
                e.setStatus(Enrollment.Status.ACTIVE);
            } else if (status.equals("completed")) {
                e.setStatus(Enrollment.Status.COMPLETED);
            } else if (status.equals("cancelled")) {
                e.setStatus(Enrollment.Status.CANCELLED);
            } else {
                System.err.println("Enter correct status.");
            }
        } catch (Exception e) {
            System.err.println("Failed to set enrollment status");
            throw new EntityNotFoundException("invalid enrollment ID");
        }
    }

    List<Enrollment> enrollments = new ArrayList<>();
}
