package com.lms.course;

public class IntroductionToPrograming implements Course{
    @Override
    public void deliverContent() {
        System.out.println("Delivering Introduction to Programming course content.");
    }

    @Override
    public String getCourseName() {
        return "Introduction to Programming";
    }
}
