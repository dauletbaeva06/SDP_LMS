package com.lms.course;

public class SoftwareDesignPattern implements Course{
    @Override
    public void deliverContent() {
        System.out.println("Delivering Software Design Patterns content.");
    }

    @Override
    public String getCourseName() {
        return "Software Design Patterns";
    }
}
