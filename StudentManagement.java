package StudentManagement;

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int id;
    float average;
    String grade;

    Student(String name, int rollNo, int id, float average, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.id = id;
        this.average = average;
        this.grade = grade;
    }
}

public class StudentManagement {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            menu();
            System.out.print("\nEnter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  // Consume newline
            
            processChoice(choice);
        }
    }

    static void processChoice(int choice) {
        switch (choice) {
            case 1: enterRecord(); break;
            case 2: showRecord(); break;
            case 3: searchRecord(); break;
            case 4: updateRecord(); break;
            case 5: deleteRecord(); break;
            case 0: System.exit(0);
            default: System.out.println("Incorrect choice. Please enter again.");
        }
    }

    static void enterRecord() {
        System.out.print("How many students do you want to enter? ");
        int count = sc.nextInt();
        sc.nextLine();  

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter data for student " + (i + 1));
            System.out.print("Enter roll no: ");
            int rollNo = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            int[] grades = new int[5];
            for (int j = 0; j < 5; j++) {
                System.out.print("Enter grade for course " + (j + 1) + " (out of 100): ");
                grades[j] = sc.nextInt();
                if (grades[j] < 0 || grades[j] > 100) {
                    System.out.println("Invalid grade input. Grade must be between 0 and 100.");
                    return;
                }
            }

            float average = (grades[0] + grades[1] + grades[2] + grades[3] + grades[4]) / 5.0f;
            String grade = (average >= 90) ? "A+" :
                           (average >= 85) ? "A" :
                           (average >= 75) ? "B+" :
                           (average >= 70) ? "B" :
                          (average >= 65) ? "B-" :
                           (average >= 60) ? "C+" :
                            (average >= 55) ? "C" :
                            (average >= 50) ? "C-" :
                            (average >= 40) ? "D" :
            
                                (average <= 40) ?  "F" :" F";

            students.add(new Student(name, rollNo, id, average, grade));
            System.out.println("Student added successfully!");
        }
    }

    static void showRecord() {
        if (students.isEmpty()) {
            System.out.println("No data entered.");
            return;
        }
        for (Student s : students) {
            System.out.println("\nStudent Data:");
            System.out.println("Roll No: " + s.rollNo);
            System.out.println("Name: " + s.name);
            System.out.println("ID: " + s.id);
            System.out.println("Average: " + s.average);
            System.out.println("Grade: " + s.grade);
        }
    }

    static void searchRecord() {
        if (students.isEmpty()) {
            System.out.println("No data entered.");
            return;
        }
        System.out.print("Enter roll number to search: ");
        int rollNo = sc.nextInt();
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                System.out.println("\nStudent Found:");
                System.out.println("Roll No: " + s.rollNo);
                System.out.println("Name: " + s.name);
                System.out.println("ID: " + s.id);
                System.out.println("Average: " + s.average);
                System.out.println("Grade: " + s.grade);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void updateRecord() {
        if (students.isEmpty()) {
            System.out.println("No data entered.");
            return;
        }
        System.out.print("Enter roll number to update: ");
        int rollNo = sc.nextInt();
        sc.nextLine();
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                System.out.print("Enter new name: ");
                s.name = sc.nextLine();
                System.out.print("Enter new ID: ");
                s.id = sc.nextInt();
                System.out.print("Enter new average: ");
                s.average = sc.nextFloat();
                System.out.print("Enter new grade: ");
                sc.nextLine();
                s.grade = sc.nextLine();
                System.out.println("Record updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void deleteRecord() {
        if (students.isEmpty()) {
            System.out.println("No data entered.");
            return;
        }
        System.out.print("Press 1 to delete all records: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            students.clear();
            System.out.println("All records deleted!");
        }
    }

    static void menu() {
        System.out.println("\n********** STUDENT RECORD MANAGEMENT SYSTEM **********");
        System.out.println("1. Enter data");
        System.out.println("2. Show data");
        System.out.println("3. Search data");
        System.out.println("4. Update data");
        System.out.println("5. Delete data");
        System.out.println("0. Exit");
    }
}

