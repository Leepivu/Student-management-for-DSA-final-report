/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asm2_dsa;

/**
 *
 * @author LE HUY VU
 */
public class SearchAlgorithms {
    public static int linearSearchById(Student[] arr, String id) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }
    public static int binarySearchById(Student[] arr, String id) {
        int low = 0;
        int high = arr.length - 1;
 
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comparison = arr[mid].getId().compareToIgnoreCase(id);
 
            if (comparison == 0) {
                return mid;
            } else if (comparison < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
