/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asm2_dsa;

/**
 *
 * @author LE HUY VU
 */

public class Student {
    private String id;
    private String name;
    private double score;
 
    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
 
    public String getId() {
        return id;
    }
 
    public String getName() {
        return name;
    }
 
    public void setName(String name) {
        this.name = name;
    }
 
    public double getScore() {
        return score;
    }
 
    public void setScore(double score) {
        this.score = score;
    }
 
    @Override
    public String toString() {
        return String.format("%-8s %-20s %-6.2f", id, name, score);
    }
}
/*public class Student {
    private int id;
    private String name;
    private double mark;
    private String rank;

    public Student(int id, String name, double mark, String rank) {
        this.id = id;
        this.name = name;
        this.mark = mark;
        this.rank = rank;
    }
    
    public void studentRanking(int markk, String rank){
        if(markk <= 5.0 && markk >= 0.0){
            rank = "Fail";
        }else if(markk <= 6.5 && markk >= 5.1){
            rank = "Medium";
        }else if(markk <= 7.5 && markk >= 6.6){
            rank = "Good";
        }else if(markk <= 9.0 && markk >= 7.6){
            rank = "Very god";
        }else if(markk <= 10.0 && markk >= 9.1){
            rank = "Excellent";
        }else{
            System.out.println("Error");
        }
        System.out.println("Student ID: " + this.id
                + "\nStudent's full name: " + this.name
                + "\nStudent's rank: " + rank);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMark() {
        return mark;
    }

    public String getRank() {
        return rank;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }
    
    
}*/
