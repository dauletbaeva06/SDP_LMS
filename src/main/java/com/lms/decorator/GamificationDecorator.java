package com.lms.decorator;

import com.lms.course.Course;

public class GamificationDecorator extends CourseDecorator {
    public GamificationDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public void deliverContent() {
        super.deliverContent();
        addGamification();
    }

    private void addGamification() {
        System.out.println(" Gamification enabled: Points & leaderboard added!");
    }
}