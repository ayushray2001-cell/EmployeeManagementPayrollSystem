package com.corejava.employeepayroll.model;
import java.util.*;
public class Department {
    private final int id; private String name, head, location;
    private final Set<Integer> employeeIds=new LinkedHashSet<>();
    public Department(int id,String name,String head,String location){if(id<=0)throw new IllegalArgumentException("Department ID must be positive.");this.id=id;setName(name);this.head=Objects.requireNonNullElse(head,"");this.location=Objects.requireNonNullElse(location,"");}
    public int getId(){return id;} public String getName(){return name;} public String getHead(){return head;} public String getLocation(){return location;}
    public Set<Integer> getEmployeeIds(){return Collections.unmodifiableSet(employeeIds);}
    public void setName(String n){if(n==null||n.isBlank())throw new IllegalArgumentException("Department name cannot be empty.");name=n.trim();}
    public void setHead(String h){head=Objects.requireNonNullElse(h,"");} public void setLocation(String l){location=Objects.requireNonNullElse(l,"");}
    public void addEmployee(int id){employeeIds.add(id);} public void removeEmployee(int id){employeeIds.remove(id);}
    @Override public String toString(){return "Department "+id+" | "+name+" | Head: "+head+" | Location: "+location+" | Employee IDs: "+employeeIds;}
}
