package com.corejava.employeepayroll.manager;
import com.corejava.employeepayroll.model.Employee;
import com.corejava.employeepayroll.exception.*;
import java.util.*;
import java.util.stream.Collectors;
public class EmployeeManager {
 private final List<Employee> employees=new ArrayList<>();
 private final Map<Integer,Employee> byId=new HashMap<>();
 public synchronized void add(Employee e)throws DuplicateEmployeeException{if(byId.containsKey(e.getId()))throw new DuplicateEmployeeException("Employee ID already exists: "+e.getId());employees.add(e);byId.put(e.getId(),e);}
 public Employee findById(int id)throws EmployeeNotFoundException{Employee e=byId.get(id);if(e==null)throw new EmployeeNotFoundException("Employee not found: "+id);return e;}
 public List<Employee> all(){return new ArrayList<>(employees);}
 public List<Employee> searchByName(String name){String q=name.toLowerCase(Locale.ROOT);return employees.stream().filter(e->e.getName().toLowerCase(Locale.ROOT).contains(q)).collect(Collectors.toList());}
 public List<Employee> bySkill(String skill){return employees.stream().filter(e->e.getSkills().contains(skill.toLowerCase(Locale.ROOT))).collect(Collectors.toList());}
 public synchronized void remove(int id)throws EmployeeNotFoundException{Employee e=findById(id);employees.remove(e);byId.remove(id);}
 public synchronized void setActive(int id,boolean active)throws EmployeeNotFoundException{findById(id).setActive(active);}
 public synchronized void updateDepartment(int id,int dept)throws EmployeeNotFoundException{findById(id).setDepartmentId(dept);}
 public Map<String,List<Employee>> groupByDepartment(){return employees.stream().collect(Collectors.groupingBy(e->"Department "+e.getDepartmentId(),LinkedHashMap::new,Collectors.toList()));}
 public Map<String,Long> countByDesignation(){return employees.stream().collect(Collectors.groupingBy(Employee::getDesignation,TreeMap::new,Collectors.counting()));}
}
