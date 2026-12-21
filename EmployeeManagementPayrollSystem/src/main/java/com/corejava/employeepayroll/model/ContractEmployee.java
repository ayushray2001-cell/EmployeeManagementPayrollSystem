package com.corejava.employeepayroll.model;
import java.time.LocalDate;
public class ContractEmployee extends Employee {
    private final double hourlyRate; private final int hoursWorked;
    public ContractEmployee(int id,String name,int age,String email,String phone,int dept,String designation,LocalDate joining,double rate,int hours){
        super(id,name,age,email,phone,dept,designation,joining);
        if(rate<0||hours<0) throw new IllegalArgumentException("Rate and hours cannot be negative.");
        hourlyRate=rate;hoursWorked=hours;
    }
    public double calculateGrossSalary(){return hourlyRate*hoursWorked;}
    public double calculateDeductions(){return 0;}
    public String getEmployeeType(){return "CONTRACT";}
}
