/*----------------------------------------------------------------------------------------
 * Copyright (c) Microsoft Corporation. All rights reserved.
 * Licensed under the MIT License. See LICENSE in the project root for license information.
 *---------------------------------------------------------------------------------------*/

package com.mycompany.app;
import java.util.function.*;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
    @Override
    public String toString() {
        return name + " - Grade: " + grade;
    }
}

public class App {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Alice", 85.0),
            new Student("Bob", 62.5),
            new Student("Charlie", 49.0),
            new Student("Diana", 77.3)
       };
       // Predicate to check if student passed
       Predicate<Student> isPassing = s -> s.grade >= 60;

       // Function to apply grade bonus
       Function<Student, Student> applyBonus = s -> new Student(s.name, s.grade + 5);

       // Consumer to print student details
       Consumer<Student> printStudent = s -> System.out.println(s);

       // Counters for pass/fail classification
       int passCount = 0;
       int failCount = 0;
       double totalGrade = 0.0;

       // Calculate totals and counts before applying any bonus
       for (Student s : students) {
           totalGrade += s.grade;
           if (isPassing.test(s)) {
               passCount++;
           } else {
               failCount++;
           }
       }

       // Compute average grade based on original grades
       double averageGrade = totalGrade / students.length;

       System.out.println("Passing Students with Bonus:\n");
       for (Student s : students) {
           if (isPassing.test(s)) {
               Student updated = applyBonus.apply(s);
               printStudent.accept(updated);
           }
       }

       System.out.println();
       System.out.println("Number of passing students: " + passCount);
       System.out.println("Number of failing students: " + failCount);
       System.out.printf("Average grade before bonus: %.2f%n", averageGrade);
    }}
