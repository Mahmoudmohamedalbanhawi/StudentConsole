package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int getPositiveNumber() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int number;
        do {
            System.out.print("Enter a positive number: ");
            while (!scanner.hasNextInt()) {
                System.out.println("That's not a valid number!");
                System.out.print("Enter a positive number: ");
                scanner.next(); // this is important!
            }
            number = scanner.nextInt();
            if (number <= 0) {
                System.out.println("The number must be positive!");
            }
        } while (number <= 0);
        return number;
    }
    public static void main(String[] args) {
     int positiveNumber = getPositiveNumber();
        System.out.println("You entered: " + positiveNumber);
        Student[] students = new Student[positiveNumber];
        // For each student, read a unique ID first. If it is already used, ask for another ID before reading the name and
        //grades.
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        for (int i = 0; i < positiveNumber; i++) {
            int id;
            while (true) {
                System.out.print("Enter unique ID for student " + (i + 1) + ": ");
                id = scanner.nextInt();
                boolean isUnique = true;
                for (int j = 0; j < i; j++) {
                    if (students[j].getId() == id) {
                        isUnique = false;
                        System.out.println("ID already used. Please enter a unique ID.");
                        break;
                    }
                }
                if (isUnique) {
                    break;
                }
            }
            scanner.nextLine(); // consume the newline
            System.out.print("Enter name for student " + (i + 1) + ": ");
            String name = scanner.nextLine();
            students[i] = new Student(id, name);
        }
        // For each grade, ask again until the value is from 0 to 100. Then create and store a Student object in every
        //array position.
        for (int i = 0; i < positiveNumber; i++) {
            double mathGrade;
            do {
                System.out.print("Enter math grade for student " + students[i].getName() + " (0-100): ");
                mathGrade = scanner.nextDouble();
                if (mathGrade < 0 || mathGrade > 100) {
                    System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                }
            } while (mathGrade < 0 || mathGrade > 100);
            students[i].setMathGrade(mathGrade);

            double scienceGrade;
            do {
                System.out.print("Enter science grade for student " + students[i].getName() + " (0-100): ");
                scienceGrade = scanner.nextDouble();
                if (scienceGrade < 0 || scienceGrade > 100) {
                    System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                }
            } while (scienceGrade < 0 || scienceGrade > 100);
            students[i].setScienceGrade(scienceGrade);
        }
        // After all students are created, print the information of each student, including their average grade
        // and whether they are passing or failing.
        for (Student student : students) {
            student.printStudentInfo();
            if (student.isPassing()) {
                System.out.println("Status: Passing");
            } else {
                System.out.println("Status: Failing");
            }}
    }
}