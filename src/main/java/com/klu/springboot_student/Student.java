package com.klu.springboot_student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int studentId = 101;
    private String name = "Ram";
    private int year = 2026;
    private String email = "ram@klu.edu";
    private String phoneNumber = "9876543210";

    private Course course;

    // Constructor Injection
    @Autowired
    public Student(Course course) {
        this.course = course;
    }

    public void display() {
        System.out.println("Student ID      : " + studentId);
        System.out.println("Student Name    : " + name);
        System.out.println("Academic Year   : " + year);
        System.out.println("Email           : " + email);
        System.out.println("Phone Number    : " + phoneNumber);
        System.out.println("Course          : " + course);
    }
}
