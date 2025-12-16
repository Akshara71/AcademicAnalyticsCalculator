package model;



import java.util.*;

public class Student extends Person {

    private int roll;
    private List<Integer> marks = new ArrayList<>();
    private int total;
    private double average;
    private String grade;

    public Student(int roll, String name) {
        super(name);
        this.roll = roll;
    }

    public int getRoll() {
        return roll;
    }

    // ✅ ADD THIS METHOD
    public void addMark(int mark) {
        marks.add(mark);
    }

    public void calculatePerformance() {
        total = 0;
        for (int m : marks) {
            total += m;
        }
        average = marks.size() > 0 ? (double) total / marks.size() : 0;

        if (average >= 90)
            grade = "A+";
        else if (average >= 80)
            grade = "A";
        else if (average >= 70)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else
            grade = "D";
    }

    public int getTotal() {
        return total;
    }

    public double getAverage() {
        return average;
    }

    public String getGrade() {
        return grade;
    }

    public String toString() {
        return roll + " " + name +
               " Total: " + total +
               " Avg: " + String.format("%.2f", average) +
               " Grade: " + grade;
    }
}
