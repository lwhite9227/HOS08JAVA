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
       System.out.println("Passing Students with Bonus:\n");
       for (Student s : students) {
           if (isPassing.test(s)) {
              Student updated = applyBonus.apply(s);
              printStudent.accept(updated);
            }  
        
        }
    }}
