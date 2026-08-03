/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asm2_dsa;

/**
 *
 * @author LE HUY VU
 */
public class StudentLinkedList {
    private static class Node {
        Student data;
        Node next;
 
        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }
 
    private Node head;
    private int size;
 
    public StudentLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void add(Student s) throws DuplicateStudentException, InvalidScoreException {
        if (s.getScore() < 0.0 || s.getScore() > 10.0) {
            throw new InvalidScoreException(
                    "Score " + s.getScore() + " is invalid. It must be between 0.0 and 10.0.");
        }
        if (exists(s.getId())) {
            throw new DuplicateStudentException(
                    "Student ID '" + s.getId() + "' already exists.");
        }
 
        Node newNode = new Node(s);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    private boolean exists(String id) {
        Node current = head;
        while (current != null) {
            if (current.data.getId().equalsIgnoreCase(id)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
    public void edit(String id, String newName, double newScore)
            throws StudentNotFoundException, InvalidScoreException {
        if (newScore < 0.0 || newScore > 10.0) {
            throw new InvalidScoreException(
                    "Score " + newScore + " is invalid. It must be between 0.0 and 10.0.");
        }
        Node current = head;
        while (current != null) {
            if (current.data.getId().equalsIgnoreCase(id)) {
                current.data.setName(newName);
                current.data.setScore(newScore);
                return;
            }
            current = current.next;
        }
        throw new StudentNotFoundException("No student found with ID '" + id + "'.");
    }
    public void delete(String id) throws StudentNotFoundException {
        if (head == null) {
            throw new StudentNotFoundException("List is empty. Cannot delete ID '" + id + "'.");
        }
        if (head.data.getId().equalsIgnoreCase(id)) {
            head = head.next;
            size--;
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getId().equalsIgnoreCase(id)) {
                current.next = current.next.next;
                size--;
                return;
            }
            current = current.next;
        }
        throw new StudentNotFoundException("No student found with ID '" + id + "'.");
    }
    public void display() {
        if (head == null) {
            System.out.println("No records to display.");
            return;
        }
        System.out.printf("%-8s %-20s %-6s%n", "ID", "Name", "Score");
        System.out.println("--------------------------------------");
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
 
    public int size() {
        return size;
    }
 
    public boolean isEmpty() {
        return head == null;
    }
 
    public Student[] toArray() {
        Student[] arr = new Student[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i] = current.data;
            current = current.next;
            i++;
        }
        return arr;
    }
}
