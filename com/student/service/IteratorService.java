package com.student.service;

import java.util.HashSet;
import java.util.Iterator;
import com.student.model.Student;

public class IteratorService {
    private HashSet<Student> students;

    // Constructor
    public IteratorService() {
        students = new HashSet<>();
    }

    // Add student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Add students from HashSet
    public void addFromHashSet(HashSet<Student> hashSet) {
        students.addAll(hashSet);
    }

    // Traverse using Iterator
    public void traverseWithIterator() {
        System.out.println("--- Iterator Traversal ---");
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println();
    }

    // Get HashSet
    public HashSet<Student> getStudents() {
        return students;
    }
}
