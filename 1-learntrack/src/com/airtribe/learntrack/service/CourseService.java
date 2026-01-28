package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    public void addCourse(String name, String description, String weeks, boolean isActive) {
        courses.add(new Course(name, description, weeks, isActive));
    }

    public void listCourses() {
        System.out.println("ID\tName\t\tActive");
        for (Course course : courses) {
            System.out.printf("%d\t%s\t\t%s\n", course.getId(), course.getCourseName(), course.isActive() ? "true" : "false");
        }
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("\n\n");
    }

    public void setCourseActive(int Id, boolean status) throws EntityNotFoundException {
        try {
            courses.get(Id).setActive(status);
        } catch (Exception e) {
            System.err.println("Invalid course ID");
            throw new EntityNotFoundException("invalid course ID");
        }
    }

    public Course searchById(int Id) throws EntityNotFoundException {
        try {
            Course course = courses.get(Id);
            System.out.printf("%s\t%s\t%s\n", course.getCourseName(), course.getDescription(), course.isActive() ? "true" : "false");
            return course;
        } catch (Exception e) {
            System.err.println("Failed to get course.");
            throw new EntityNotFoundException("invalid course ID");
        }
    }

    static List<Course> courses = new ArrayList<>();
}
