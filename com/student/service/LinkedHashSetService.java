package com.student.service;

import java.util.LinkedHashSet;
import java.util.ArrayList;
import com.student.model.Student;

public class LinkedHashSetService {
    private LinkedHashSet<Student> students;

    // Constructor
    public LinkedHashSetService() {
        students = new LinkedHashSet<>();
    }

    // Add student to LinkedHashSet
    public void addStudent(Student student) {
        students.add(student);
    }

    // Add students from ArrayList
    public void addFromArrayList(ArrayList<Student> arrayList) {
        students.addAll(arrayList);
    }

    // Display all students
    public void displayAllStudents() {
        System.out.println("--- LinkedHashSet ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    // Get LinkedHashSet
    public LinkedHashSet<Student> getStudents() {
        return students;
    }
}
