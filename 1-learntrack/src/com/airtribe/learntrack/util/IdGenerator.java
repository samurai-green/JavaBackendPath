package com.airtribe.learntrack.util;

public class IdGenerator {
    private IdGenerator() {
    }

    public static IdGenerator getInstance() {
        if (currentInstance == null) {
            currentInstance = new IdGenerator();
        }
        return currentInstance;
    }

    public static int getNextStudentId() {
        getInstance();
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        getInstance();
        return courseIdCounter++;
    }

    private static IdGenerator currentInstance = null;
    private static int studentIdCounter = 0;
    private static int courseIdCounter = 0;
}
