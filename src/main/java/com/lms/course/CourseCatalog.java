package com.lms.course;

import java.util.*;

public class CourseCatalog {

    public static List<Course> getCourses() {
        List<Course> courses = new ArrayList<>();
        courses.add(new LinearAlgebra());
        courses.add(new WebTechnologies());
        courses.add(new IntroductionToPrograming());
        courses.add(new SoftwareDesignPattern());
        return courses;
    }

    public static void displayCourses() {
        System.out.println("\n Available Courses:");
        for (Course c : getCourses()) {
            System.out.println("- " + c.getCourseName());
        }
    }
}