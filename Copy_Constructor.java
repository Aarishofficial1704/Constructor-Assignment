package com.Constructor;

class StudentRecord {

    int rollNumber;
    String studentName;
    int marks;

    StudentRecord(int rollNumber, String studentName, int marks) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.marks = marks;
    }

    StudentRecord(StudentRecord s) {
        this.rollNumber = s.rollNumber;
        this.studentName = s.studentName;
        this.marks = s.marks;
    }

    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {
        StudentRecord s1 = new StudentRecord(101, "Aarish", 90);
        StudentRecord s2 = new StudentRecord(s1);
        s2.marks = 75;
        System.out.println("Original Student:");
        
        s1.display();
        System.out.println("Copied Student:");
        s2.display();
    }
}

