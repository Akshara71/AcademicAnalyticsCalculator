package model;

import java.util.*;

public class AcademicPerformanceApp {

    static Map<Integer, Student> studentMap = new HashMap<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- ACADEMIC PERFORMANCE ANALYTICS ---");
            System.out.println("1. Load Students");
            System.out.println("2. Load Marks");
            System.out.println("3. Display Report");
            System.out.println("4. Rank List");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            try {
                switch (ch) {
                    case 1:
                        new StudentCsvReader("students.csv", studentMap).readFile();
                        System.out.println("Students loaded successfully");
                        break;

                    case 2:
                        new MarksCsvReader("marks.csv", studentMap).readFile();
                        System.out.println("Marks loaded successfully");
                        break;

                    case 3:
                        for (Student s : studentMap.values()) {
                            System.out.println(s);
                        }
                        break;

                    case 4:
                        List<Student> list = new ArrayList<>(studentMap.values());
                        list.sort((a, b) -> b.getTotal() - a.getTotal());
                        int rank = 1;
                        for (Student s : list) {
                            System.out.println(rank++ + ". " + s);
                        }
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
