package com.student.service;

import java.util.HashSet;
import java.util.ArrayList;
import com.student.model.Student;

public class HashSetService {
    private HashSet<Student> students;

    // Constructor
    public HashSetService() {
        students = new HashSet<>();
    }

    // Add student to HashSet
    public void addStudent(Student student) {
        students.add(student);
    }

    // Add students from ArrayList
    public void addFromArrayList(ArrayList<Student> arrayList) {
        students.addAll(arrayList);
    }

    // Display all students
    public void displayAllStudents() {
        System.out.println("--- HashSet ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    // Get HashSet
    public HashSet<Student> getStudents() {
        return students;
    }
}
