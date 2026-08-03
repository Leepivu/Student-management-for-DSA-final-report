/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asm2_dsa;

/**
 *
 * @author LE HUY VU
 */
public class ExceptionDemo {
    public static void demoWithoutHandling() throws DuplicateStudentException, InvalidScoreException {
        StudentLinkedList list = new StudentLinkedList();
        list.add(new Student("S001", "Nguyen Van A", 8.5));
        list.add(new Student("S001", "Tran Thi B", 7.0));
    }
 
    public static void demoWithHandling() {
        StudentLinkedList list = new StudentLinkedList();
        try {
            list.add(new Student("S001", "Nguyen Van A", 8.5));
            list.add(new Student("S001", "Tran Thi B", 7.0));
        } catch (DuplicateStudentException | InvalidScoreException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
    }
}
