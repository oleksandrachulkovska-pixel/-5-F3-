package org.example.collections;

import java.util.Comparator;

// Сортування студентів за ідентифікатором
public class StudentIdComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.getId(), s2.getId());
    }
}