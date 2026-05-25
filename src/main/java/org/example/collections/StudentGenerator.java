package org.example.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StudentGenerator {
    private static final String[] NAMES = {
            "Ivan", "Petro", "Olena", "Anna", "Mykola",
            "Andrii", "Oksana", "Dmytro", "Iryna", "Serhii"
    };

    private static final Random random = new Random();

    public static List<Student> generateStudents(int count) {
        List<Student> students = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            String name = NAMES[random.nextInt(NAMES.length)];
            int grade = 60 + random.nextInt(41);
            students.add(new Student(i, name, grade));
        }

        return students;
    }

    public static List<BadStudent> generateBadStudents(int count) {
        List<BadStudent> students = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            String name = NAMES[random.nextInt(NAMES.length)];
            int grade = 60 + random.nextInt(41);
            students.add(new BadStudent(i, name, grade));
        }

        return students;
    }
}