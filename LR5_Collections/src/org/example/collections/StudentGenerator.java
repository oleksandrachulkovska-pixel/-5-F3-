package org.example.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StudentGenerator {

    private static final String[] NAMES = {
            "Олександр",
            "Марія",
            "Андрій",
            "Софія",
            "Дмитро",
            "Анна",
            "Максим",
            "Олена",
            "Іван",
            "Катерина"
    };

    private static final Random random = new Random(25);

    // Створення звичайних студентів
    public static List<Student> generateStudents(int count) {

        List<Student> students = new ArrayList<>();

        for (int i = 1; i <= count; i++) {

            String name = NAMES[random.nextInt(NAMES.length)];

            int grade = 60 + random.nextInt(41);

            students.add(new Student(i, name, grade));
        }

        return students;
    }

    // Створення студентів для перевірки колізій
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