package com.lms.course;

public interface Course {
    void deliverContent();
    default String getCourseName() {
        return "Generic Course";
    }
}