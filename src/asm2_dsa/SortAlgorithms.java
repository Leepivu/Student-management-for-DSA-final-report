/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asm2_dsa;

/**
 *
 * @author LE HUY VU
 */
public class SortAlgorithms {
    public static void bubbleSortByScoreDescending(Student[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getScore() < arr[j + 1].getScore()) {
                    Student temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
    public static void quickSortById(Student[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionById(arr, low, high);
            quickSortById(arr, low, pivotIndex - 1);
            quickSortById(arr, pivotIndex + 1, high);
        }
    }
    private static int partitionById(Student[] arr, int low, int high) {
        String pivot = arr[high].getId();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].getId().compareTo(pivot) <= 0) {
                i++;
                Student temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Student temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}
