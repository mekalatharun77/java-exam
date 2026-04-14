package com.student.service;

import java.util.ArrayList;
import java.util.LinkedList;
import com.student.model.Student;

public class LinkedListService {
    private LinkedList<Student> students;

    // Constructor
    public LinkedListService() {
        students = new LinkedList<>();
    }

    // Convert ArrayList to LinkedList
    public void convertFromArrayList(ArrayList<Student> arrayList) {
        students.addAll(arrayList);
        System.out.println("Converted ArrayList to LinkedList");
    }

    // Add student at the beginning
    public void addAtBeginning(Student student) {
        students.addFirst(student);
        System.out.println("Student added at beginning!");
    }

    // Remove last element
    public void removeLastElement() {
        if (!students.isEmpty()) {
            students.removeLast();
            System.out.println("Last element removed!");
        }
    }

    // Display all students
    public void displayAllStudents() {
        System.out.println("--- LinkedList ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    // Get LinkedList
    public LinkedList<Student> getStudents() {
        return students;
    }
}
