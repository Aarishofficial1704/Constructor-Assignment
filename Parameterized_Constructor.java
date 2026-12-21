package com.Constructor;

class Employee {
    int employeeId;
    String employeeName;
    double salary;

    Employee(int id, String name, double sal) {
        employeeId = id;
        employeeName = name;
        salary = sal;
    }

    void calculateAnnualSalary() {
        double annualSalary = salary * 12;
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Monthly Salary: " + salary);
        System.out.println("Annual Salary: " + annualSalary);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Arun", 25000);
        Employee e2 = new Employee(102, "Divya", 35000);
        Employee e3 = new Employee(103, "Kumar", 40000);

        e1.calculateAnnualSalary();
        e2.calculateAnnualSalary();
        e3.calculateAnnualSalary();
    }
}