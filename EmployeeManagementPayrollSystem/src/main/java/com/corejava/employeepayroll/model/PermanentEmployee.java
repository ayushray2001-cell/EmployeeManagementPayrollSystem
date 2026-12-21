package com.corejava.employeepayroll.model;
import java.time.LocalDate;
public class PermanentEmployee extends Employee {
    private final double basicSalary, hra, da, allowances, deductions;
    public PermanentEmployee(int id,String name,int age,String email,String phone,int dept,String designation,LocalDate joining,
                             double basic,double hra,double da,double allowances,double deductions){
        super(id,name,age,email,phone,dept,designation,joining);
        if(basic<0||hra<0||da<0||allowances<0||deductions<0) throw new IllegalArgumentException("Salary components cannot be negative.");
        this.basicSalary=basic;this.hra=hra;this.da=da;this.allowances=allowances;this.deductions=deductions;
    }
    public double calculateGrossSalary(){return basicSalary+hra+da+allowances;}
    public double calculateDeductions(){return deductions;}
    public String getEmployeeType(){return "PERMANENT";}
}
