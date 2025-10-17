package com.lms.student;

import com.lms.course.Course;
import java.util.ArrayList;
import java.util.List;

public class Student {
    private int id;
    private String name;
    private String email;
    private List<Course> enrolledCourses;

    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.enrolledCourses = new ArrayList<>();
    }

    public void enroll(Course course) {
        enrolledCourses.add(course);
        System.out.println(" " + name + " enrolled in: " + course.getCourseName());
    }

    public void startLearning(String courseName) {
        for (Course c : enrolledCourses) {
            if (c.getCourseName().equalsIgnoreCase(courseName)) {
                System.out.println("\n " + name + " is starting " + courseName + "...");
                c.deliverContent();
                return;
            }
        }
        System.out.println(" " + name + " is not enrolled in " + courseName + ".");
    }

    public void completeCourse(String courseName) {
        for (Course c : enrolledCourses) {
            if (c.getCourseName().equalsIgnoreCase(courseName)) {
                System.out.println(" " + name + " completed '" + courseName + "'. Notification sent.\n");
                return;
            }
        }
        System.out.println(" Cannot complete a course not enrolled in.");
    }

    public String getName() {
        return name;
    }

    public void viewEnrolledCourses() {
        System.out.println("\n Courses " + name + " is enrolled in:");
        if (enrolledCourses.isEmpty()) {
            System.out.println("No courses enrolled yet.");
        } else {
            for (Course c : enrolledCourses) {
                System.out.println("- " + c.getCourseName());
            }
        }
    }

    public void displayInfo() {
        System.out.println("\n--- Student Information ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        viewEnrolledCourses();
    }
}
