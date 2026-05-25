package org.example.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    private static final int VARIANT_OBJECT_COUNT = 100;
    private static final int MEASURE_COUNT = 100_000;

    public static void main(String[] args) {
        System.out.println("===== LAB 5: JAVA COLLECTIONS FRAMEWORK =====");
        System.out.println("Variant 20");
        System.out.println("Object count: 100");
        System.out.println("Comparable: id");
        System.out.println("Comparator: grade");
        System.out.println("HashMap key: id");
        System.out.println("equals()/hashCode(): id");

        List<Student> students = new ArrayList<>(
                StudentGenerator.generateStudents(VARIANT_OBJECT_COUNT)
        );

        System.out.println("\nInitial ArrayList:");
        printStudents(students);

        System.out.println("\nSorting ArrayList using Comparable by id:");
        Collections.sort(students);
        printStudents(students);

        System.out.println("\nSorting ArrayList using Comparator by grade:");
        Collections.sort(students, new StudentGradeComparator());
        printStudents(students);

        System.out.println("\nTesting HashSet uniqueness:");
        Set<Student> studentSet = new HashSet<>();
        studentSet.addAll(students);

        Student duplicate = new Student(1, "Duplicate", 100);
        boolean added = studentSet.add(duplicate);

        System.out.println("HashSet size after adding 100 students = " + students.size());
        System.out.println("Trying to add duplicate student with id = 1");
        System.out.println("Was duplicate added? " + added);
        System.out.println("HashSet size = " + studentSet.size());

        System.out.println("\nTesting HashMap with id as key:");
        Map<Integer, Student> studentMap = new HashMap<>();

        for (Student student : students) {
            studentMap.put(student.getId(), student);
        }

        System.out.println("HashMap size = " + studentMap.size());

        int searchId = 10;
        Student found = studentMap.get(searchId);

        System.out.println("Searching student with id = " + searchId);
        System.out.println("Result: " + found);

        System.out.println("\nPerformance experiment for HashMap<Integer, Student>:");
        int[] sizes = {50, 1000, 10000};

        for (int size : sizes) {
            long time = measureIntegerKeyHashMapGet(size);
            System.out.println("Elements: " + size + ", average get() time: " + time + " ns");
        }

        System.out.println("\nCollision experiment:");
        for (int size : sizes) {
            long normalTime = measureNormalStudentHashMapGet(size);
            long badTime = measureBadStudentHashMapGet(size);

            System.out.println("Elements: " + size);
            System.out.println("Normal hashCode(): " + normalTime + " ns");
            System.out.println("Bad hashCode(): " + badTime + " ns");
        }
    }

    private static void printStudents(List<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static long measureIntegerKeyHashMapGet(int count) {
        List<Student> students = StudentGenerator.generateStudents(count);
        Map<Integer, Student> map = new HashMap<>();

        for (Student student : students) {
            map.put(student.getId(), student);
        }

        int searchId = count;

        for (int i = 0; i < 10_000; i++) {
            map.get(searchId);
        }

        long start = System.nanoTime();

        for (int i = 0; i < MEASURE_COUNT; i++) {
            map.get(searchId);
        }

        long end = System.nanoTime();

        return (end - start) / MEASURE_COUNT;
    }

    private static long measureNormalStudentHashMapGet(int count) {
        List<Student> students = StudentGenerator.generateStudents(count);
        Map<Student, Student> map = new HashMap<>();

        for (Student student : students) {
            map.put(student, student);
        }

        Student searchKey = new Student(count, "Search", 0);

        for (int i = 0; i < 10_000; i++) {
            map.get(searchKey);
        }

        long start = System.nanoTime();

        for (int i = 0; i < MEASURE_COUNT; i++) {
            map.get(searchKey);
        }

        long end = System.nanoTime();

        return (end - start) / MEASURE_COUNT;
    }

    private static long measureBadStudentHashMapGet(int count) {
        List<BadStudent> students = StudentGenerator.generateBadStudents(count);
        Map<BadStudent, BadStudent> map = new HashMap<>();

        for (BadStudent student : students) {
            map.put(student, student);
        }

        BadStudent searchKey = new BadStudent(count, "Search", 0);

        for (int i = 0; i < 10_000; i++) {
            map.get(searchKey);
        }

        long start = System.nanoTime();

        for (int i = 0; i < MEASURE_COUNT; i++) {
            map.get(searchKey);
        }

        long end = System.nanoTime();

        return (end - start) / MEASURE_COUNT;
    }
}