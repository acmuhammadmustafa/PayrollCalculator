package com.pluralsight;

import java.io.*;

public class Main {

    public static void main(String[] args) {
    //ask user which filenames to use:
        String inputFilename = ConsoleHelper.promptForString("Enter the name of the employee file to process");
        String outputFilename = ConsoleHelper.promptForString("Enter the name of the payroll file to create");

    //for each line, write a single output to the file:




        try {

        //open the write file:

            FileWriter fileWriter = new FileWriter(outputFilename);
            BufferedWriter bufWriter = new BufferedWriter(fileWriter);
            bufWriter.write("id|name|gross pay");

        //open the read file:

            FileReader fileReader = new FileReader(inputFilename);
            BufferedReader buffReader = new BufferedReader(fileReader);

        //begin reading one line at a time:

            String line;
            while ((line = buffReader.readLine()) != null) {
                EmployeeInfo emp = makeEmployeeFromCode(line);
                bufWriter.write(emp.getEmpID()+"|"+emp.getEmpName()+"|"+emp.getGrossPay()+"\n");
            }

        // close both files:

            buffReader.close();
            fileReader.close();
            bufWriter.close();
            fileWriter.close();

        } catch (Exception e) {
            System.out.print("Something's wrong..");
        }

    }

    public static EmployeeInfo makeEmployeeFromCode (String code){

            String[] parts = code.split("\\|");

            int empID = Integer.parseInt(parts[0]);
            String empName = parts[1];
            float empHoursWorked = Float.parseFloat(parts[2]);
            double empPayRate = Double.parseDouble(parts[3]);

        return new EmployeeInfo(empID, empName, empHoursWorked, empPayRate);
    }

//    public static void displayEmployee(EmployeeInfo e){
//        System.out.printf("Employee ID: %d | %s worked %.1f hours at a rate of $%.2f and earned $%.2f\n", e.getEmpID(),e.getEmpName(),e.getEmpHoursWorked(),e.getEmpPayRate(),e.getGrossPay());
//    }



}

