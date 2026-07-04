package com.staticmethods;

public class Student {

    static String companyName;

    int employeeId;
    String employeeName;

    static void companyInfo() {
        companyName = "Infosys";
        System.out.println("Company Name : " + companyName);
    }

    void employeeInfo() {
        employeeId = 1001;
        employeeName = "Ram";

        System.out.println("Employee ID : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
    }

    public static void main(String[] args) {
        Student obj = new Student();

        companyInfo();
        obj.employeeInfo();
    }
}