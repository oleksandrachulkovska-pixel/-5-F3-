package org.example.collections;

import java.util.Objects;

public class BadStudent {

    private int id;
    private String name;
    private int grade;

    public BadStudent(int id, String name, int grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof BadStudent)) {
            return false;
        }

        BadStudent student = (BadStudent) obj;

        return id == student.id;
    }

    // Навмисно однаковий хеш-код для всіх об'єктів
    @Override
    public int hashCode() {
        return 1;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Ім'я: " + name +
                " | Оцінка: " + grade;
    }
}