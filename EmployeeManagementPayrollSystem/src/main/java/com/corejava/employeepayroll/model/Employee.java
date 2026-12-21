package com.corejava.employeepayroll.model;

import java.time.LocalDate;
import java.util.*;

public abstract class Employee {
    private final int id;
    private String name;
    private int age;
    private String email;
    private String contactNumber;
    private int departmentId;
    private String designation;
    private LocalDate joiningDate;
    private final Set<String> skills = new HashSet<>();
    private boolean active = true;

    protected Employee(int id, String name, int age, String email, String contactNumber,
                       int departmentId, String designation, LocalDate joiningDate) {
        if (id <= 0) throw new IllegalArgumentException("Employee ID must be positive.");
        this.id = id;
        setName(name); setAge(age); setEmail(email);
        this.contactNumber = Objects.requireNonNullElse(contactNumber, "");
        this.departmentId = departmentId;
        this.designation = Objects.requireNonNullElse(designation, "Not assigned");
        this.joiningDate = Objects.requireNonNullElse(joiningDate, LocalDate.now());
    }
    public abstract double calculateGrossSalary();
    public abstract double calculateDeductions();
    public double calculateNetSalary() { return calculateGrossSalary() - calculateDeductions(); }
    public abstract String getEmployeeType();
    public int getId(){ return id; }
    public String getName(){ return name; }
    public int getAge(){ return age; }
    public String getEmail(){ return email; }
    public String getContactNumber(){ return contactNumber; }
    public int getDepartmentId(){ return departmentId; }
    public String getDesignation(){ return designation; }
    public LocalDate getJoiningDate(){ return joiningDate; }
    public Set<String> getSkills(){ return Collections.unmodifiableSet(skills); }
    public boolean isActive(){ return active; }
    public void setName(String name){ if(name==null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty."); this.name=name.trim(); }
    public void setAge(int age){ if(age<18 || age>100) throw new IllegalArgumentException("Age must be between 18 and 100."); this.age=age; }
    public void setEmail(String email){ if(email==null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("Invalid email address."); this.email=email.trim(); }
    public void setContactNumber(String contactNumber){ this.contactNumber=Objects.requireNonNullElse(contactNumber, ""); }
    public void setDepartmentId(int departmentId){ this.departmentId=departmentId; }
    public void setDesignation(String designation){ if(designation==null || designation.isBlank()) throw new IllegalArgumentException("Designation cannot be empty."); this.designation=designation.trim(); }
    public void setActive(boolean active){ this.active=active; }
    public boolean addSkill(String skill){ if(skill==null || skill.isBlank()) throw new IllegalArgumentException("Skill cannot be empty."); return skills.add(skill.trim().toLowerCase(Locale.ROOT)); }
    public boolean removeSkill(String skill){ return skills.remove(skill.trim().toLowerCase(Locale.ROOT)); }
    @Override public boolean equals(Object o){ return this==o || o instanceof Employee e && id==e.id; }
    @Override public int hashCode(){ return Integer.hashCode(id); }
    @Override public String toString(){ return String.format("ID: %d | %-20s | %-10s | %-18s | Dept: %d | %s | Gross: %.2f | Net: %.2f | Skills: %s",
        id,name,getEmployeeType(),designation,departmentId,active?"ACTIVE":"INACTIVE",calculateGrossSalary(),calculateNetSalary(),skills); }
}
