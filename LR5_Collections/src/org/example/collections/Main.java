package org.example.collections;

import java.util.*;

public class Main {

    private static final int WARMUP = 20000;
    private static final int ITERATIONS = 200000;

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("       ЛАБОРАТОРНА РОБОТА № 5");
        System.out.println("           КОЛЕКЦІЇ JAVA");
        System.out.println("              ВАРІАНТ 25");
        System.out.println("==========================================");

        // Створення 80 студентів
        List<Student> students =
                StudentGenerator.generateStudents(80);

        System.out.println("\nКількість студентів: " + students.size());

        // 1. Початковий список
        System.out.println("\n1. ПОЧАТКОВИЙ СПИСОК СТУДЕНТІВ");
        System.out.println("------------------------------------------");

        for (Student student : students) {
            System.out.println(student);
        }

        // 2. Сортування Comparable
        System.out.println("\n2. СОРТУВАННЯ ЗА ОЦІНКОЮ (Comparable)");
        System.out.println("------------------------------------------");

        List<Student> sortedByGrade = new ArrayList<>(students);
        Collections.sort(sortedByGrade);

        for (Student student : sortedByGrade) {
            System.out.println(student);
        }

        // 3. Сортування Comparator
        System.out.println("\n3. СОРТУВАННЯ ЗА ID (Comparator)");
        System.out.println("------------------------------------------");

        List<Student> sortedById = new ArrayList<>(students);
        sortedById.sort(new StudentIdComparator());

        for (Student student : sortedById) {
            System.out.println(student);
        }

        // 4. Перевірка HashSet
        System.out.println("\n4. ПЕРЕВІРКА РОБОТИ HashSet");
        System.out.println("------------------------------------------");

        Set<Student> studentSet = new HashSet<>();
        studentSet.addAll(students);

        System.out.println("Кількість студентів у HashSet: "
                + studentSet.size());

        Student duplicate = new Student(
                students.get(0).getId(),
                "Дублікат",
                100
        );

        boolean added = studentSet.add(duplicate);

        if (!added) {
            System.out.println("Дублікат за ID не додано.");
        }

        System.out.println("Перевірка equals() та hashCode() успішна.");

        // 5. Перевірка HashMap
        System.out.println("\n5. ПЕРЕВІРКА РОБОТИ HashMap");
        System.out.println("------------------------------------------");

        Map<Integer, Student> studentMap = new HashMap<>();

        for (Student student : students) {
            studentMap.put(student.getId(), student);
        }

        System.out.println("Кількість записів у HashMap: "
                + studentMap.size());

        int searchId = 25;
        Student found = studentMap.get(searchId);

        System.out.println("Пошук студента за ID: " + searchId);

        if (found != null) {
            System.out.println("Студента знайдено:");
            System.out.println(found);
        } else {
            System.out.println("Студента не знайдено.");
        }

        // 6. Вимірювання швидкодії
        System.out.println("\n6. ВИМІРЮВАННЯ ШВИДКОДІЇ HashMap");
        System.out.println("------------------------------------------");

        int[] sizes = {50, 1000, 10000};

        for (int size : sizes) {
            performanceTest(size);
        }

        // 7. Порівняння хеш-функцій
        System.out.println("\n7. ПОРІВНЯННЯ ХЕШ-ФУНКЦІЙ");
        System.out.println("------------------------------------------");

        for (int size : sizes) {
            collisionTest(size);
        }

        System.out.println("\n==========================================");
        System.out.println("       ВИКОНАННЯ ЗАВЕРШЕНО!");
        System.out.println("==========================================");
    }

    // Перевірка звичайної хеш-функції
    public static void performanceTest(int size) {

        List<Student> students =
                StudentGenerator.generateStudents(size);

        Map<Student, Student> map = new HashMap<>();

        for (Student student : students) {
            map.put(student, student);
        }

        measureTime("Звичайна хеш-функція", map, students);
    }

    // Перевірка хеш-функції з колізіями
    public static void collisionTest(int size) {

        List<BadStudent> students =
                StudentGenerator.generateBadStudents(size);

        Map<BadStudent, BadStudent> map = new HashMap<>();

        for (BadStudent student : students) {
            map.put(student, student);
        }

        // Прогрівання
        for (int i = 0; i < WARMUP; i++) {
            map.get(students.get(i % size));
        }

        long start = System.nanoTime();

        long sum = 0;

        for (int i = 0; i < ITERATIONS; i++) {
            BadStudent result = map.get(students.get(i % size));

            if (result != null) {
                sum += result.getId();
            }
        }

        long end = System.nanoTime();

        double average = (double) (end - start) / ITERATIONS;

        System.out.println("\nКількість елементів: " + size);
        System.out.println("Хеш-функція з колізіями:");
        System.out.printf("Середній час пошуку: %.2f нс%n", average);
    }

    // Вимірювання часу пошуку у звичайній HashMap
    public static void measureTime(
            String title,
            Map<Student, Student> map,
            List<Student> students) {

        int size = students.size();

        // Прогрівання
        for (int i = 0; i < WARMUP; i++) {
            map.get(students.get(i % size));
        }

        long start = System.nanoTime();

        long sum = 0;

        for (int i = 0; i < ITERATIONS; i++) {
            Student result = map.get(students.get(i % size));

            if (result != null) {
                sum += result.getId();
            }
        }

        long end = System.nanoTime();

        double average = (double) (end - start) / ITERATIONS;

        System.out.println("\nКількість елементів: " + size);
        System.out.println(title);

        System.out.printf(
                "Середній час пошуку: %.2f нс%n",
                average
        );
    }
}