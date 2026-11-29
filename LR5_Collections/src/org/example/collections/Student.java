package org.example.collections;

import java.util.Objects;

public class Student implements Comparable<Student> {

    private int id;
    private String name;
    private int grade;

    public Student(int id, String name, int grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    // Природне сортування за оцінкою
    @Override
    public int compareTo(Student other) {
        int result = Integer.compare(this.grade, other.grade);

        if (result == 0) {
            return Integer.compare(this.id, other.id);
        }

        return result;
    }

    // Порівняння студентів за ID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student student = (Student) obj;

        return id == student.id;
    }

    // Хеш-код за ID
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Ім'я: " + name +
                " | Оцінка: " + grade;
    }
}