package org.example;

public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount = 0;
    public Student(String name, double mathGrade, double scienceGrade) {
        this.id = ++studentCount;
        this.name = name;
        this.mathGrade = mathGrade;
        this.scienceGrade = scienceGrade;
    }
    public Student(int id , String name)
    {
        this.id = id;
        this.name = name;
        this.mathGrade = 0.0;
        this.scienceGrade = 0.0;
    }
    // getters for fields
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getMathGrade() {
        return mathGrade;
    }
    public double getScienceGrade() {
        return scienceGrade;
    }
    // setters for grades
    public void setMathGrade(double mathGrade) {
        // validate grade is between 0 and 100
        if (mathGrade < 0 || mathGrade > 100) {
            throw new IllegalArgumentException("Math grade must be between 0 and 100");
        }
        this.mathGrade = mathGrade;
    }
    public void setScienceGrade(double scienceGrade) {
        // validate grade is between 0 and 100
        if (scienceGrade < 0 || scienceGrade > 100) {
            throw new IllegalArgumentException("Science grade must be between 0 and 100");
        }
        this.scienceGrade = scienceGrade;
    }
    public double calculateAverage() {
        return (mathGrade + scienceGrade) / 2;
    }
    public boolean isPassing() {
        return calculateAverage() >= 60;
    }
    public void printStudentInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Math Grade: " + mathGrade);
        System.out.println("Science Grade: " + scienceGrade);
        System.out.println("Average Grade: " + calculateAverage());
        System.out.println("Passing: " + (isPassing() ? "Pass" : "fail"));
    }

}
