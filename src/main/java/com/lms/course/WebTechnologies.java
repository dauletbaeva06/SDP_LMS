package com.lms.course;

public class WebTechnologies implements Course {
    @Override
    public void deliverContent() {
        System.out.println("Delivering Web Technologies course content.");
    }

    @Override
    public String getCourseName() {
        return "Web Technologies";
    }
}
