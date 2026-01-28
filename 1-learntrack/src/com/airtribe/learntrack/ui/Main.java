package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        StringBuilder sb = new StringBuilder();
        sb.append("1. Add new student\n");
        sb.append("2. View all students\n");
        sb.append("3. Search student by ID\n");
        sb.append("4. Deactivate a student\n");
        sb.append("5. Add new course\n");
        sb.append("6. View all courses\n");
        sb.append("7. Activate/Deactivate a course\n");
        sb.append("8. Enroll student in a course\n");
        sb.append("9. View enrollments for a student\n");
        sb.append("10. Mark enrollment status completed/cancelled\n");

        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                System.out.println(sb);
                System.out.print("Enter the number for the option: ");

                String input = scanner.nextLine();
                int option = Integer.parseInt(input);

                try {
                    switch (option) {
                        case 1:
                            // add a new student
                            System.out.print("Enter first name: ");
                            String firstName = scanner.nextLine();
                            System.out.print("Enter last name: ");
                            String lastName = scanner.nextLine();
                            System.out.print("Enter email (leave empty if not available): ");

                            String email = scanner.nextLine().trim();
                            if (email.isEmpty()) {
                                studentService.addStudent(firstName, lastName);
                            } else {
                                studentService.addStudent(firstName, lastName, email);
                            }
                            continue;
                        case 2:
                            // view all students
                            studentService.listStudents();
                            continue;
                        case 3:
                            // search student by ID
                            System.out.print("Enter the student ID: ");
                            int Id = Integer.parseInt(scanner.nextLine());
                            studentService.searchById(Id);
                            continue;
                        case 4:
                            // remove a student
                            System.out.print("Enter the student ID: ");
                            int studentToRemove = Integer.parseInt(scanner.nextLine());
                            studentService.removeStudent(studentToRemove);
                            continue;
                        case 5:
                            // add a new course
                            System.out.print("Enter course name: ");
                            String courseName = scanner.nextLine().trim();
                            System.out.print("Enter course description: ");
                            String description = scanner.nextLine().trim();
                            System.out.print("Enter course duration (week): ");
                            String weeks = scanner.nextLine().trim();
                            System.out.print("Is course active? (true/false): ");
                            String isActive = scanner.nextLine().trim().toLowerCase();

                            if (isActive.equals("true")) {
                                courseService.addCourse(courseName, description, weeks, true);
                            } else if (isActive.equals("false")) {
                                courseService.addCourse(courseName, description, weeks, false);
                            } else {
                                System.out.println("Invalid input");
                            }
                            continue;
                        case 6:
                            // view all courses
                            courseService.listCourses();
                            continue;
                        case 7:
                            // activate/deactivate a course
                            System.out.print("Enter course ID: ");
                            int courseId = Integer.parseInt(scanner.nextLine());
                            System.out.print("Is course active? (true/false): ");
                            String setActive = scanner.nextLine().trim().toLowerCase();

                            if (setActive.equals("true")) {
                                courseService.setCourseActive(courseId, true);
                            } else if (setActive.equals("false")) {
                                courseService.setCourseActive(courseId, false);
                            } else {
                                System.out.println("Invalid input");
                            }
                            continue;
                        case 8:
                            // enroll student in course
                            System.out.print("Enter student ID: ");
                            int sid = Integer.parseInt(scanner.nextLine());
                            System.out.print("Enter course ID: ");
                            int cid = Integer.parseInt(scanner.nextLine());
                            String date = "2026-1-1"; // hardcoding date
                            enrollmentService.enrollStudent(sid, cid, date);
                            continue;
                        case 9:
                            // view enrollments for student
                            System.out.print("Enter student ID: ");
                            int studentId = Integer.parseInt(scanner.nextLine());
                            enrollmentService.viewEnrollments(studentId);
                            continue;
                        case 10:
                            // mark enrollment active/completed/cancelled
                            System.out.print("Enter enrollment ID: ");
                            int enrollId = Integer.parseInt(scanner.nextLine());
                            System.out.print("Enter status [active/completed/cancelled]: ");
                            String status = scanner.nextLine().trim().toLowerCase();
                            enrollmentService.setEnrollmentStatus(enrollId, status);
                            continue;
                        default:
                            System.out.println("Enter valid option ID");
                    }
                } catch (EntityNotFoundException e) {
                    System.err.println(e);
                }
            }
        } catch(Exception e) {
            System.err.println("Error encountered, Exiting...");
        }
    }
}