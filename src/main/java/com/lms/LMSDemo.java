package com.lms;

import com.lms.course.*;
import com.lms.decorator.*;
import com.lms.StudentPortalFacade;
import com.lms.student.Student;

import java.util.*;

public class LMSDemo {

    public static void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Welcome to the Online Education Platform!");
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter your Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your Email: ");
        String email = scanner.nextLine();

        Student student = new Student(id, name, email);
        StudentPortalFacade portal = new StudentPortalFacade(student);

        System.out.println("\n Available Courses:");
        List<Course> catalog = CourseCatalog.getCourses();
        for (int i = 0; i < catalog.size(); i++) {
            System.out.println((i + 1) + ". " + catalog.get(i).getCourseName());
        }

        System.out.print("\nEnter course number to enroll: ");
        int courseChoice = Integer.parseInt(scanner.nextLine());
        Course chosenCourse = catalog.get(courseChoice - 1);

        System.out.println("\n Available Course Enhancements:");
        System.out.println("1. Certificate");
        System.out.println("2. Mentor Support");
        System.out.println("3. Gamification");
        System.out.println("4. Certificate + Mentor Support");
        System.out.println("5. Certificate + Gamification");
        System.out.println("6. Mentor Support + Gamification");
        System.out.println("7. All three");
        System.out.println("8. None");
        System.out.print("Choose enhancement option: ");
        int enhancement = Integer.parseInt(scanner.nextLine());

        Course decoratedCourse = switch (enhancement) {
            case 1 -> new CertificateDecorator(chosenCourse);
            case 2 -> new MentorSupportDecorator(chosenCourse);
            case 3 -> new GamificationDecorator(chosenCourse);
            case 4 -> new MentorSupportDecorator(new CertificateDecorator(chosenCourse));
            case 5 -> new GamificationDecorator(new CertificateDecorator(chosenCourse));
            case 6 -> new GamificationDecorator(new MentorSupportDecorator(chosenCourse));
            case 7 -> new GamificationDecorator(new MentorSupportDecorator(new CertificateDecorator(chosenCourse)));
            default -> chosenCourse;
        };

        // Enroll the student through the facade
        portal.enrollInCourse(decoratedCourse);

        System.out.println("\nWould you like to start learning this course? (yes/no): ");
        String start = scanner.nextLine();
        if (start.equalsIgnoreCase("yes")) {
            portal.startLearning(chosenCourse.getCourseName());
        }

        System.out.println("\nWould you like to complete the course? (yes/no): ");
        String complete = scanner.nextLine();
        if (complete.equalsIgnoreCase("yes")) {
            portal.completeCourse(chosenCourse.getCourseName());
        }

        System.out.println("\n Learning Journey Completed!");
        student.displayInfo();

        scanner.close();
    }
}
