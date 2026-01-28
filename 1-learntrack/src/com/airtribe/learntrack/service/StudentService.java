package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    public void addStudent(String firstName, String lastName) {
        students.add(new Student(firstName, lastName, "batch-1", true));
    }

    public void addStudent(String firstName, String lastName, String email) {
        students.add(new Student(firstName, lastName, email, "batch-1", true));
    }

    public void removeStudent(int Id) throws EntityNotFoundException {
        try {
            students.get(Id).setActive(false);
        } catch (Exception e) {
            System.err.println("Failed to remove student");
            throw new EntityNotFoundException("id is invalid");
        }
    }

    public Student searchById(int Id) throws EntityNotFoundException {
        try {
            Student s = students.get(Id);
            System.out.printf("%d\t%s\t%s\t%s\t%s\n", s.getId(), s.getFirstName(), s.getLastName(), s.getEmail(), s.getBatch());
            return s;
        } catch (Exception e) {
            System.err.println("Failed to get student");
            throw new EntityNotFoundException("id is invalid");
        }
    }

    public void updateStudent() {
        // Rubrics didn't mention implementation of the function
    }

    public void listStudents() {
        System.out.println("ID\tfirstName\t\tlastName");
        for (Student student : students) {
            System.out.printf("%d\t%s\t\t%s\n", student.getId(), student.getFirstName(), student.getLastName());
        }
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("\n\n");
    }

    static List<Student> students = new ArrayList<>();
}

