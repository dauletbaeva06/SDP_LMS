package com.lms.decorator;

import com.lms.course.Course;

abstract class CourseDecorator implements Course {
    protected Course decoratedCourse;

    public CourseDecorator(Course decoratedCourse) {
        this.decoratedCourse = decoratedCourse;
    }

    @Override
    public void deliverContent() {
        decoratedCourse.deliverContent();
    }

    @Override
    public String getCourseName() {
        return decoratedCourse.getCourseName();
    }
}