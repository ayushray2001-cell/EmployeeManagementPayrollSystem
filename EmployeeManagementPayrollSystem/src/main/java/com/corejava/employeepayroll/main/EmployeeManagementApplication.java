package com.corejava.employeepayroll.main;

import com.corejava.employeepayroll.model.*;
import com.corejava.employeepayroll.manager.*;
import com.corejava.employeepayroll.exception.*;
import com.corejava.employeepayroll.util.InputValidator;
import java.time.LocalDate;
import java.util.*;

public class EmployeeManagementApplication {
 private final Scanner scanner=new Scanner(System.in);
 private final EmployeeManager employees=new EmployeeManager();
 private final DepartmentManager departments=new DepartmentManager();
 private final PayrollManager payroll=new PayrollManager();

 public static void main(String[] args){new EmployeeManagementApplication().run();}
 private EmployeeManagementApplication(){seed();}
 private void seed(){
  departments.add(new Department(1,"Development","Asha Rao","Bengaluru"));
  departments.add(new Department(2,"Human Resources","Rahul Shah","Bengaluru"));
  try{
   PermanentEmployee a=new PermanentEmployee(101,"Ananya Sharma",28,"ananya@example.com","9876543210",1,"Java Developer",LocalDate.now().minusYears(2),60000,24000,6000,5000,8000);a.addSkill("Java");a.addSkill("SQL");employees.add(a);departments.assign(a,1);
   ContractEmployee b=new ContractEmployee(102,"Rohan Mehta",31,"rohan@example.com","9876543211",1,"QA Engineer",LocalDate.now().minusMonths(8),600,160);b.addSkill("Testing");b.addSkill("Java");employees.add(b);departments.assign(b,1);
   Intern c=new Intern(103,"Diya Nair",22,"diya@example.com","9876543212",2,"HR Intern",LocalDate.now().minusMonths(2),15000,2000);c.addSkill("Communication");employees.add(c);departments.assign(c,2);
  }catch(Exception e){throw new IllegalStateException(e);}
 }
 public void run(){
  System.out.println("\n==============================================\n EMPLOYEE MANAGEMENT & PAYROLL SYSTEM\n==============================================");
  boolean running=true;while(running){menu();int choice=InputValidator.readInt(scanner,"Choose option: ");try{switch(choice){
   case 1->addEmployee();case 2->listEmployees();case 3->searchEmployee();case 4->updateEmployee();case 5->removeEmployee();case 6->manageStatus();
   case 7->manageDepartments();case 8->manageSkills();case 9->payrollMenu();case 10->reports();case 11->bulkPayroll();case 12->threadSafetyDemo();
   case 0->running=false;default->System.out.println("Invalid option.");
  }}catch(Exception e){System.out.println("Operation failed: "+e.getMessage());}}
  payroll.close();scanner.close();System.out.println("Application closed. In-memory data has been cleared.");
 }
 private void menu(){System.out.println("\n--- MAIN MENU ---\n1 Add employee\n2 View all employees\n3 Search employee\n4 Update employee\n5 Remove employee\n6 Activate/deactivate employee\n7 Department management\n8 Skills management\n9 Payroll & queue management\n10 Reports\n11 Bulk payroll (multithreaded)\n12 Thread-safety demonstration\n0 Exit");}
 private Employee createEmployee(int id){
  String name=InputValidator.readText(scanner,"Name: ");int age=InputValidator.readInt(scanner,"Age: ");String email=InputValidator.readText(scanner,"Email: ");String phone=InputValidator.readText(scanner,"Contact number: ");
  int dept=InputValidator.readInt(scanner,"Department ID: ");String designation=InputValidator.readText(scanner,"Designation: ");LocalDate joining=LocalDate.now();
  System.out.println("1 Permanent | 2 Contract | 3 Intern");int type=InputValidator.readInt(scanner,"Employee type: ");
  return switch(type){
   case 1->new PermanentEmployee(id,name,age,email,phone,dept,designation,joining,InputValidator.readDouble(scanner,"Basic salary: "),InputValidator.readDouble(scanner,"HRA: "),InputValidator.readDouble(scanner,"DA: "),InputValidator.readDouble(scanner,"Allowances: "),InputValidator.readDouble(scanner,"Deductions: "));
   case 2->new ContractEmployee(id,name,age,email,phone,dept,designation,joining,InputValidator.readDouble(scanner,"Hourly rate: "),InputValidator.readInt(scanner,"Hours worked: "));
   case 3->new Intern(id,name,age,email,phone,dept,designation,joining,InputValidator.readDouble(scanner,"Stipend: "),InputValidator.readDouble(scanner,"Allowance: "));
   default->throw new IllegalArgumentException("Invalid employee type.");
  };
 }
 private void addEmployee()throws Exception{int id=InputValidator.readInt(scanner,"Employee ID: ");Employee e=createEmployee(id);employees.add(e);if(e.getDepartmentId()>0)departments.assign(e,e.getDepartmentId());System.out.println("Employee added.");}
 private void listEmployees(){employees.all().forEach(System.out::println);if(employees.all().isEmpty())System.out.println("No employees.");}
 private void searchEmployee()throws Exception{System.out.println("1 By ID | 2 By name | 3 By skill");int c=InputValidator.readInt(scanner,"Search: ");if(c==1)System.out.println(employees.findById(InputValidator.readInt(scanner,"ID: ")));else if(c==2)employees.searchByName(InputValidator.readText(scanner,"Name contains: ")).forEach(System.out::println);else if(c==3)employees.bySkill(InputValidator.readText(scanner,"Skill: ")).forEach(System.out::println);}
 private void updateEmployee()throws Exception{Employee e=employees.findById(InputValidator.readInt(scanner,"Employee ID: "));e.setName(InputValidator.readText(scanner,"New name: "));e.setDesignation(InputValidator.readText(scanner,"New designation: "));System.out.println("Updated: "+e);}
 private void removeEmployee()throws Exception{int id=InputValidator.readInt(scanner,"Employee ID: ");Employee e=employees.findById(id);if(e.getDepartmentId()>0)departments.find(e.getDepartmentId()).removeEmployee(id);employees.remove(id);System.out.println("Removed.");}
 private void manageStatus()throws Exception{Employee e=employees.findById(InputValidator.readInt(scanner,"Employee ID: "));e.setActive(!e.isActive());System.out.println("Employee is now "+(e.isActive()?"ACTIVE":"INACTIVE"));}
 private void manageDepartments()throws Exception{System.out.println("1 Add | 2 List | 3 Assign employee | 4 Remove");int c=InputValidator.readInt(scanner,"Choice: ");if(c==1){departments.add(new Department(InputValidator.readInt(scanner,"ID: "),InputValidator.readText(scanner,"Name: "),InputValidator.readText(scanner,"Head: "),InputValidator.readText(scanner,"Location: ")));System.out.println("Added.");}else if(c==2)departments.all().forEach(System.out::println);else if(c==3){Employee e=employees.findById(InputValidator.readInt(scanner,"Employee ID: "));departments.assign(e,InputValidator.readInt(scanner,"Department ID: "));System.out.println("Assigned.");}else if(c==4)departments.remove(InputValidator.readInt(scanner,"Department ID: "));}
 private void manageSkills()throws Exception{Employee e=employees.findById(InputValidator.readInt(scanner,"Employee ID: "));System.out.println("Current skills: "+e.getSkills()+" | 1 Add 2 Remove");int c=InputValidator.readInt(scanner,"Choice: ");String skill=InputValidator.readText(scanner,"Skill: ");if(c==1)System.out.println(e.addSkill(skill)?"Skill added.":"Duplicate skill ignored.");else if(c==2)System.out.println(e.removeSkill(skill)?"Skill removed.":"Skill not found.");}
 private void payrollMenu()throws Exception{System.out.println("1 Enqueue employee | 2 View queue | 3 Process next | 4 Payroll history | 5 Find result by employee ID");int c=InputValidator.readInt(scanner,"Choice: ");if(c==1){payroll.enqueue(employees.findById(InputValidator.readInt(scanner,"Employee ID: ")));System.out.println("Queued.");}else if(c==2){System.out.println("Queue head: "+payroll.peek());payroll.pending().forEach(System.out::println);}else if(c==3)System.out.println(payroll.processNext());else if(c==4)payroll.history().forEach(System.out::println);else if(c==5)System.out.println(payroll.findByEmployee(InputValidator.readInt(scanner,"Employee ID: ")).orElse(null));}
 private void reports(){System.out.println("--- Department-wise employees ---");departments.groupEmployees(employees.all()).forEach((k,v)->System.out.println(k+" -> "+v));System.out.println("--- Designation counts ---");employees.countByDesignation().forEach((k,v)->System.out.println(k+": "+v));employees.all().stream().filter(e->e.isActive()).min(Comparator.comparingDouble(Employee::calculateNetSalary)).ifPresent(e->System.out.println("Lowest net salary: "+e));employees.all().stream().max(Comparator.comparingDouble(Employee::calculateNetSalary)).ifPresent(e->System.out.println("Highest net salary: "+e));}
 private void bulkPayroll()throws Exception{List<Employee> selected=employees.all();System.out.println("Submitting "+selected.size()+" employee payroll tasks...");payroll.bulkProcess(selected).forEach(System.out::println);}
 private void threadSafetyDemo(){int n=100000;System.out.println("Expected increments: "+(4*n));System.out.println("Unsafe count++ result (may vary): "+payroll.demonstrateUnsafeCounter(n));System.out.println("Synchronized count result: "+payroll.demonstrateSafeCounter(n));System.out.println("AtomicInteger is used for unique payroll IDs; ConcurrentHashMap tracks concurrent results.");}
}
