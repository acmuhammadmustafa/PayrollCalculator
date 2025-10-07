package com.pluralsight;

import java.io.*;

public class Main {
    public static void main(String[] args) {


        String line = null;
        try {

            FileReader fileReader = new FileReader("payroll.csv");
            BufferedReader buffReader = new BufferedReader(fileReader);

            while ((line = buffReader.readLine()) != null) {
                System.out.println(line);
            }


        } catch (Exception e) {
            System.out.println("Something's wrong..");
        }


//        public static EmployeeInfo makeEmployeeFromCode(String line){
//
//        String[] parts = line.split("\\|");
//
//        int empID = Integer.parseInt(parts[0]);
//        String empName = parts[1];
//        float empHoursWorked = Float.parseFloat(parts[3]);
//        double empPayRate = Double.parseDouble(parts[4]);
//
//        return new EmployeeInfo(empID, empName, empHoursWorked, empPayRate);
//    }
//    public static void displayEmployee(EmployeeInfo e){
//        System.out.printf("%d %s worked %.1f hours at a rate of %.2f and earned %.2f", e.getEmpID(),e.getEmpName(),e.getEmpHoursWorked(),e.getEmpPayRate(),e.getGrossPay());
//    }
    }
}