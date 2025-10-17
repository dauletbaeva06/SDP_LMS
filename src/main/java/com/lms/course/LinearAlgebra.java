package com.lms.course;

public class LinearAlgebra implements Course {
    @Override
    public void deliverContent() {
        System.out.println("Delivering Linear Algebra course content.");
    }

    @Override
    public String getCourseName() {
        return "Linear Algebra";
    }
}
