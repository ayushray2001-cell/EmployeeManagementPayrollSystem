package com.corejava.employeepayroll.model;
import java.time.LocalDate;
public class Intern extends Employee {
    private final double stipend, allowance;
    public Intern(int id,String name,int age,String email,String phone,int dept,String designation,LocalDate joining,double stipend,double allowance){
        super(id,name,age,email,phone,dept,designation,joining);
        if(stipend<0||allowance<0) throw new IllegalArgumentException("Stipend and allowance cannot be negative.");
        this.stipend=stipend;this.allowance=allowance;
    }
    public double calculateGrossSalary(){return stipend+allowance;}
    public double calculateDeductions(){return 0;}
    public String getEmployeeType(){return "INTERN";}
}
