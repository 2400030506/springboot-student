package com.klu.springboot_student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringbootStudentApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(SpringbootStudentApplication.class, args);

        Student student = context.getBean(Student.class);
        student.display();
    }
}