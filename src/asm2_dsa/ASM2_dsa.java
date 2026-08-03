/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package asm2_dsa;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author LE HUY VU
 */
public class ASM2_dsa {

    /**
     * @param args the command line arguments
     */
    private static StudentLinkedList students = new StudentLinkedList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws DuplicateStudentException, InvalidScoreException {
        seedSampleData();
        
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAdd();
                    break;
                case "2":
                    handleEdit();
                    break;
                case "3":
                    handleDelete();
                    break;
                case "4":
                    students.display();
                    break;
                case "5":
                    handleSort();
                    break;
                case "6":
                    handleSearch();
                    break;
                case "7":
                    TestRunner.run();
                    break;
                case "8":
                    ExceptionDemo.demoWithoutHandling();
                    break;
                case "9":
                    ExceptionDemo.demoWithHandling();
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from the menu.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Student Record Management System =====");
        System.out.println("1. Add student");
        System.out.println("2. Edit student");
        System.out.println("3. Delete student");
        System.out.println("4. Display all students");
        System.out.println("5. Sort students");
        System.out.println("6. Search student");
        /*System.out.println("7. Run automated test cases (P5)");
        System.out.println("8. Demo: error WITHOUT try-catch (for report screenshot)");
        System.out.println("9. Demo: error WITH try-catch (for report screenshot)");*/
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void handleAdd() {
        try {
            System.out.print("Enter ID: ");
            String id = scanner.nextLine().trim();
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter score (0.0 - 10.0): ");
            double score = Double.parseDouble(scanner.nextLine().trim());

            students.add(new Student(id, name, score));
            System.out.println("Student added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Error: score must be a number.");
        } catch (DuplicateStudentException | InvalidScoreException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleEdit() {
        try {
            System.out.print("Enter ID of student to edit: ");
            String id = scanner.nextLine().trim();
            System.out.print("Enter new name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter new score (0.0 - 10.0): ");
            double score = Double.parseDouble(scanner.nextLine().trim());

            students.edit(id, name, score);
            System.out.println("Student updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Error: score must be a number.");
        } catch (StudentNotFoundException | InvalidScoreException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleDelete() {
        try {
            System.out.print("Enter ID of student to delete: ");
            String id = scanner.nextLine().trim();
            students.delete(id);
            System.out.println("Student deleted successfully.");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleSort() {
        if (students.isEmpty()) {
            System.out.println("No records to sort.");
            return;
        }
        System.out.println("1. Bubble Sort (rank by score, highest first)");
        System.out.println("2. Quick Sort (order by ID, ascending)");
        System.out.print("Choose an option: ");
        String choice = scanner.nextLine().trim();

        Student[] arr = students.toArray();
        if (choice.equals("1")) {
            SortAlgorithms.bubbleSortByScoreDescending(arr);
            System.out.println("Ranked by score (Bubble Sort):");
        } else if (choice.equals("2")) {
            SortAlgorithms.quickSortById(arr, 0, arr.length - 1);
            System.out.println("Ordered by ID (Quick Sort):");
        } else {
            System.out.println("Invalid option.");
            return;
        }
        printArray(arr);
    }

    private static void handleSearch() {
        if (students.isEmpty()) {
            System.out.println("No records to search.");
            return;
        }
        System.out.println("1. Linear Search (by ID)");
        System.out.println("2. Binary Search (by ID)");
        System.out.print("Choose an option: ");
        String choice = scanner.nextLine().trim();
        System.out.print("Enter ID to search for: ");
        String id = scanner.nextLine().trim();

        int index;
        if (choice.equals("1")) {
            Student[] arr = students.toArray();
            index = SearchAlgorithms.linearSearchById(arr, id);
            reportSearchResult(arr, index);
        } else if (choice.equals("2")) {
            Student[] arr = students.toArray();
            SortAlgorithms.quickSortById(arr, 0, arr.length - 1);
            System.out.println("(Array sorted by ID with Quick Sort first, as Binary Search requires it.)");
            index = SearchAlgorithms.binarySearchById(arr, id);
            reportSearchResult(arr, index);
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static void reportSearchResult(Student[] arr, int index) {
        if (index == -1) {
            System.out.println("No student found with that ID.");
        } else {
            System.out.println("Found: " + arr[index]);
        }
    }

    private static void printArray(Student[] arr) {
        System.out.printf("%-8s %-20s %-6s%n", "ID", "Name", "Score");
        System.out.println("--------------------------------------");
        for (Student s : arr) {
            System.out.println(s);
        }
    }

    private static void seedSampleData() {
        try {
            students.add(new Student("S001", "Nguyen Van A", 8.5));
            students.add(new Student("S002", "Tran Thi B", 6.0));
            students.add(new Student("S003", "Le Van C", 9.2));
            students.add(new Student("S004", "Pham Thi D", 7.4));
            students.add(new Student("S005", "Hoang Van E", 5.8));
        } catch (DuplicateStudentException | InvalidScoreException e) {
            // Cannot happen with this fixed seed data.
        }
    }
}