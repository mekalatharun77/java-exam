package com.student.main;

import com.student.model.Student;
import com.student.service.*;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("========== Student Course Enrollment System ==========\n");

        // Part 1: Create students
        Student s1 = new Student(101, "Alice Johnson", "Java");
        Student s2 = new Student(102, "Bob Smith", "Python");
        Student s3 = new Student(103, "Charlie Brown", "C++");
        Student s4 = new Student(104, "Diana Prince", "Web Development");
        Student s5 = new Student(105, "Eve Wilson", "Data Science");

        // Part 2: ArrayList Service
        System.out.println("=== Part 1 & 2: ArrayList ===");
        ArrayListService arrayListService = new ArrayListService();
        arrayListService.addStudent(s1);
        arrayListService.addStudent(s2);
        arrayListService.addStudent(s3);
        arrayListService.addStudent(s4);
        arrayListService.addStudent(s5);
        arrayListService.displayAllStudents();

        // Part 3: Duplicate Handling Service
        System.out.println("=== Part 3: Duplicate Handling ===");
        DuplicateService duplicateService = new DuplicateService();
        duplicateService.addStudent(s1);
        duplicateService.addStudent(s2);
        duplicateService.addStudent(s3);
        Student duplicate = new Student(101, "Duplicate Student", "Java"); // ID 101 already exists
        duplicateService.addStudent(duplicate);
        duplicateService.displayAllStudents();

        // Part 4: LinkedList Service
        System.out.println("=== Part 4: LinkedList ===");
        LinkedListService linkedListService = new LinkedListService();
        linkedListService.convertFromArrayList(arrayListService.getStudents());
        linkedListService.displayAllStudents();

        System.out.println("Adding new student at beginning...");
        Student s6 = new Student(106, "Frank Miller", "Mobile Development");
        linkedListService.addAtBeginning(s6);
        linkedListService.displayAllStudents();

        System.out.println("Removing last element...");
        linkedListService.removeLastElement();
        linkedListService.displayAllStudents();

        // Part 5: HashSet Service
        System.out.println("=== Part 5: HashSet ===");
        HashSetService hashSetService = new HashSetService();
        hashSetService.addFromArrayList(arrayListService.getStudents());
        hashSetService.displayAllStudents();

        // Part 6: LinkedHashSet Service
        System.out.println("=== Part 6: LinkedHashSet ===");
        LinkedHashSetService linkedHashSetService = new LinkedHashSetService();
        linkedHashSetService.addFromArrayList(arrayListService.getStudents());
        linkedHashSetService.displayAllStudents();

        // Part 7: Iterator Service
        System.out.println("=== Part 7: Iterator Traversal ===");
        IteratorService iteratorService = new IteratorService();
        iteratorService.addFromHashSet(hashSetService.getStudents());
        iteratorService.traverseWithIterator();

        System.out.println("========== End of Execution ==========");
    }
}
