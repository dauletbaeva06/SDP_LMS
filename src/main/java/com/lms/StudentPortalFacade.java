package com.lms;

import com.lms.course.Course;
import com.lms.student.Student;
import java.util.HashMap;
import java.util.Map;

public class StudentPortalFacade {
    private Student student;
    private Map<String, Boolean> courseProgress; // tracks completion status

    public StudentPortalFacade(Student student) {
        this.student = student;
        this.courseProgress = new HashMap<>();
    }

    public void enrollInCourse(Course course) {
        student.enroll(course);
        courseProgress.put(course.getCourseName(), false);
        sendNotification(" You have successfully enrolled in " + course.getCourseName());
    }

    public void startLearning(String courseName) {
        if (!courseProgress.containsKey(courseName)) {
            System.out.println(" You must enroll in the course first.");
            return;
        }
        student.startLearning(courseName);
        sendNotification(" You started learning " + courseName);
    }

    public void completeCourse(String courseName) {
        if (!courseProgress.containsKey(courseName)) {
            System.out.println("️ You cannot complete a course you haven't enrolled in.");
            return;
        }

        student.completeCourse(courseName);
        courseProgress.put(courseName, true);
        sendNotification("Congratulations! You completed " + courseName + ".");
    }

    public void showProgress() {
        System.out.println("\n Learning Progress for " + student.getName() + ":");
        for (Map.Entry<String, Boolean> entry : courseProgress.entrySet()) {
            String status = entry.getValue() ? " Completed" : " In Progress";
            System.out.println("- " + entry.getKey() + ": " + status);
        }
    }

    private void sendNotification(String message) {
        System.out.println(" Notification: " + message);
    }
}
