package com.lms.decorator;

import com.lms.course.Course;

public class CertificateDecorator extends CourseDecorator {
    public CertificateDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public void deliverContent() {
        super.deliverContent();
        addCertificate();
    }

    private void addCertificate() {
        System.out.println(" Certificate will be granted upon completion.");
    }
}
