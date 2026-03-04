package com.klu.springboot_student;

import org.springframework.stereotype.Component;

@Component
public class Course {

    private String courseName = "Spring Boot";
    private int duration = 6;

    public String getCourseName() {
        return courseName;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return courseName + " (" + duration + " months)";
    }
}