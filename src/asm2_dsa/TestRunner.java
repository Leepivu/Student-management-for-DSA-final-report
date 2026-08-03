/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asm2_dsa;

/**
 *
 * @author LE HUY VU
 */
public class TestRunner {
    private static int passCount = 0;
    private static int failCount = 0;
 
    public static void run() {
        passCount = 0;
        failCount = 0;
        System.out.println("===== RUNNING TEST CASES =====\n");
 
        testAddValidStudent();
        testAddDuplicateId();
        testAddScoreTooLow();
        testAddScoreTooHigh();
        testEditExistingStudent();
        testEditNonExistentStudent();
        testEditInvalidScore();
        testDeleteExistingStudent();
        testDeleteNonExistentStudent();
        testDeleteFromEmptyList();
        testLinearSearchFound();
        testLinearSearchNotFound();
        testBinarySearchFound();
        testBinarySearchNotFound();
        testBubbleSortByScoreDescending();
        testQuickSortByIdAscending();
 
        System.out.println("\n===== TEST SUMMARY: " + passCount + " passed, "
                + failCount + " failed (out of " + (passCount + failCount) + ") =====");
    }
 
    private static void check(int caseNumber, String description, boolean condition) {
        if (condition) {
            System.out.println("Test " + caseNumber + " [PASS] - " + description);
            passCount++;
        } else {
            System.out.println("Test " + caseNumber + " [FAIL] - " + description);
            failCount++;
        }
    }
 
    // 1. Adding a valid, unique student should succeed and increase the size.
    private static void testAddValidStudent() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            check(1, "Add valid student succeeds", list.size() == 1);
        } catch (Exception e) {
            check(1, "Add valid student succeeds (threw " + e + ")", false);
        }
    }
 
    // 2. Adding a student with an ID that already exists should throw DuplicateStudentException.
    private static void testAddDuplicateId() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.add(new Student("S001", "Tran Thi B", 7.0));
            check(2, "Add duplicate ID throws DuplicateStudentException", false);
        } catch (DuplicateStudentException e) {
            check(2, "Add duplicate ID throws DuplicateStudentException", true);
        } catch (Exception e) {
            check(2, "Add duplicate ID throws DuplicateStudentException (wrong type: " + e + ")", false);
        }
    }
 
    // 3. A score below 0.0 should be rejected.
    private static void testAddScoreTooLow() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S002", "Le Van C", -1.0));
            check(3, "Add score below 0.0 throws InvalidScoreException", false);
        } catch (InvalidScoreException e) {
            check(3, "Add score below 0.0 throws InvalidScoreException", true);
        } catch (Exception e) {
            check(3, "Add score below 0.0 throws InvalidScoreException (wrong type: " + e + ")", false);
        }
    }
 
    // 4. A score above 10.0 should be rejected.
    private static void testAddScoreTooHigh() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S003", "Pham Thi D", 15.0));
            check(4, "Add score above 10.0 throws InvalidScoreException", false);
        } catch (InvalidScoreException e) {
            check(4, "Add score above 10.0 throws InvalidScoreException", true);
        } catch (Exception e) {
            check(4, "Add score above 10.0 throws InvalidScoreException (wrong type: " + e + ")", false);
        }
    }
 
    // 5. Editing an existing student should update its fields.
    private static void testEditExistingStudent() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.edit("S001", "Nguyen Van A (updated)", 9.0);
            Student[] arr = list.toArray();
            check(5, "Edit existing student updates name and score",
                    arr[0].getName().equals("Nguyen Van A (updated)") && arr[0].getScore() == 9.0);
        } catch (Exception e) {
            check(5, "Edit existing student updates name and score (threw " + e + ")", false);
        }
    }
 
    // 6. Editing an ID that does not exist should throw StudentNotFoundException.
    private static void testEditNonExistentStudent() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.edit("S999", "Nobody", 5.0);
            check(6, "Edit non-existent student throws StudentNotFoundException", false);
        } catch (StudentNotFoundException e) {
            check(6, "Edit non-existent student throws StudentNotFoundException", true);
        } catch (Exception e) {
            check(6, "Edit non-existent student throws StudentNotFoundException (wrong type: " + e + ")", false);
        }
    }
 
    // 7. Editing with an invalid score should throw InvalidScoreException.
    private static void testEditInvalidScore() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.edit("S001", "Nguyen Van A", 12.0);
            check(7, "Edit with invalid score throws InvalidScoreException", false);
        } catch (InvalidScoreException e) {
            check(7, "Edit with invalid score throws InvalidScoreException", true);
        } catch (Exception e) {
            check(7, "Edit with invalid score throws InvalidScoreException (wrong type: " + e + ")", false);
        }
    }
 
    // 8. Deleting an existing student should reduce the size and remove the record.
    private static void testDeleteExistingStudent() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.delete("S001");
            check(8, "Delete existing student removes the record", list.size() == 0 && list.isEmpty());
        } catch (Exception e) {
            check(8, "Delete existing student removes the record (threw " + e + ")", false);
        }
    }
 
    // 9. Deleting an ID that does not exist should throw StudentNotFoundException.
    private static void testDeleteNonExistentStudent() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.delete("S999");
            check(9, "Delete non-existent student throws StudentNotFoundException", false);
        } catch (StudentNotFoundException e) {
            check(9, "Delete non-existent student throws StudentNotFoundException", true);
        } catch (Exception e) {
            check(9, "Delete non-existent student throws StudentNotFoundException (wrong type: " + e + ")", false);
        }
    }
 
    // 10. Deleting from an empty list should throw StudentNotFoundException, not crash.
    private static void testDeleteFromEmptyList() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.delete("S001");
            check(10, "Delete from empty list throws StudentNotFoundException", false);
        } catch (StudentNotFoundException e) {
            check(10, "Delete from empty list throws StudentNotFoundException", true);
        } catch (Exception e) {
            check(10, "Delete from empty list throws StudentNotFoundException (wrong type: " + e + ")", false);
        }
    }
 
    // 11. Linear search should find an ID that is present, at the correct index.
    private static void testLinearSearchFound() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.add(new Student("S002", "Tran Thi B", 7.0));
            int index = SearchAlgorithms.linearSearchById(list.toArray(), "S002");
            check(11, "Linear search finds an existing ID", index == 1);
        } catch (Exception e) {
            check(11, "Linear search finds an existing ID (threw " + e + ")", false);
        }
    }
 
    // 12. Linear search should return -1 for an ID that is not present.
    private static void testLinearSearchNotFound() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            int index = SearchAlgorithms.linearSearchById(list.toArray(), "S999");
            check(12, "Linear search returns -1 for a missing ID", index == -1);
        } catch (Exception e) {
            check(12, "Linear search returns -1 for a missing ID (threw " + e + ")", false);
        }
    }
 
    // 13. Binary search should find an ID that is present, once the array is sorted by ID.
    private static void testBinarySearchFound() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S003", "Le Van C", 6.0));
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.add(new Student("S002", "Tran Thi B", 7.0));
            Student[] arr = list.toArray();
            SortAlgorithms.quickSortById(arr, 0, arr.length - 1);
            int index = SearchAlgorithms.binarySearchById(arr, "S002");
            check(13, "Binary search finds an existing ID after sorting", index == 1);
        } catch (Exception e) {
            check(13, "Binary search finds an existing ID after sorting (threw " + e + ")", false);
        }
    }
 
    // 14. Binary search should return -1 for an ID that is not present.
    private static void testBinarySearchNotFound() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.add(new Student("S002", "Tran Thi B", 7.0));
            Student[] arr = list.toArray();
            SortAlgorithms.quickSortById(arr, 0, arr.length - 1);
            int index = SearchAlgorithms.binarySearchById(arr, "S999");
            check(14, "Binary search returns -1 for a missing ID", index == -1);
        } catch (Exception e) {
            check(14, "Binary search returns -1 for a missing ID (threw " + e + ")", false);
        }
    }
 
    // 15. Bubble sort should order students by score, highest first.
    private static void testBubbleSortByScoreDescending() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 6.0));
            list.add(new Student("S002", "Tran Thi B", 9.5));
            list.add(new Student("S003", "Le Van C", 7.5));
            Student[] arr = list.toArray();
            SortAlgorithms.bubbleSortByScoreDescending(arr);
            check(15, "Bubble sort orders scores descending (9.5, 7.5, 6.0)",
                    arr[0].getScore() == 9.5 && arr[1].getScore() == 7.5 && arr[2].getScore() == 6.0);
        } catch (Exception e) {
            check(15, "Bubble sort orders scores descending (threw " + e + ")", false);
        }
    }
 
    // 16. Quick sort should order students by ID, ascending.
    private static void testQuickSortByIdAscending() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S003", "Le Van C", 7.5));
            list.add(new Student("S001", "Nguyen Van A", 6.0));
            list.add(new Student("S002", "Tran Thi B", 9.5));
            Student[] arr = list.toArray();
            SortAlgorithms.quickSortById(arr, 0, arr.length - 1);
            check(16, "Quick sort orders IDs ascending (S001, S002, S003)",
                    arr[0].getId().equals("S001") && arr[1].getId().equals("S002") && arr[2].getId().equals("S003"));
        } catch (Exception e) {
            check(16, "Quick sort orders IDs ascending (threw " + e + ")", false);
        }
    }
}
