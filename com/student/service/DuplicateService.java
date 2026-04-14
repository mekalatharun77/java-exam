package com.student.service;

import java.util.ArrayList;
import com.student.model.Student;

public class DuplicateService {
    private ArrayList<Student> students;

    // Constructor
    public DuplicateService() {
        students = new ArrayList<>();
    }

    // Add student with duplicate check
    public void addStudent(Student student) {
        if (isDuplicate(student.getId())) {
            System.out.println("Duplicate not added!");
        } else {
            students.add(student);
            System.out.println("Student added successfully!");
        }
    }

    // Check if student with given ID already exists
    private boolean isDuplicate(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return true;
            }
        }
        return false;
    }

    // Display all students
    public void displayAllStudents() {
        System.out.println("--- Duplicate Handling ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    // Get ArrayList
    public ArrayList<Student> getStudents() {
        return students;
    }
}
