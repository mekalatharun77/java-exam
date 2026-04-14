package com.student.service;

import java.util.ArrayList;
import com.student.model.Student;

public class ArrayListService {
    private ArrayList<Student> students;

    // Constructor
    public ArrayListService() {
        students = new ArrayList<>();
    }

    // Add students to ArrayList
    public void addStudent(Student student) {
        students.add(student);
    }

    // Display all students
    public void displayAllStudents() {
        System.out.println("--- ArrayList ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    // Get ArrayList for other services
    public ArrayList<Student> getStudents() {
        return students;
    }
}
