package com.pluralsight;

public class EmployeeInfo {
    // Properties
     private int empID;
     private String empName;
     private double empHoursWorked;
     private double empPayRate;

    public EmployeeInfo(int empID, String empName, double empHoursWorked, double empPayRate) {
        this.empID = empID;
        this.empName = empName;
        this.empHoursWorked = empHoursWorked;
        this.empPayRate = empPayRate;
    }

    public int getEmpID() {
        return empID;
    }

    public void setEmpID(int empID) {
        this.empID = empID;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public double getEmpHoursWorked() {
        return empHoursWorked;
    }

    public void setEmpHoursWorked(double empHoursWorked) {
        this.empHoursWorked = empHoursWorked;
    }

    public double getEmpPayRate() {
        return empPayRate;
    }

    public void setEmpPayRate(double empPayRate) {
        this.empPayRate = empPayRate;
    }

    public double getGrossPay(){
        if (empHoursWorked > 40){
            return (40 * empPayRate) + ((empHoursWorked - 40) * empPayRate * 1.5);
        }
        else{
            return empHoursWorked * empPayRate;
        }
    }


}

