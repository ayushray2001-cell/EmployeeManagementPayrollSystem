package com.corejava.employeepayroll.manager;
import com.corejava.employeepayroll.model.*;
import com.corejava.employeepayroll.exception.*;
import java.util.*;
import java.util.stream.Collectors;
public class DepartmentManager {
 private final Map<Integer,Department> departments=new HashMap<>();
 public void add(Department d){if(departments.putIfAbsent(d.getId(),d)!=null)throw new IllegalArgumentException("Department ID already exists.");}
 public Department find(int id)throws DepartmentNotFoundException{Department d=departments.get(id);if(d==null)throw new DepartmentNotFoundException("Department not found: "+id);return d;}
 public Collection<Department> all(){return new TreeMap<>(departments).values();}
 public void remove(int id)throws DepartmentNotFoundException{Department d=find(id);if(!d.getEmployeeIds().isEmpty())throw new IllegalStateException("Cannot remove a department that still has employees.");departments.remove(id);}
 public void assign(Employee e,int departmentId)throws DepartmentNotFoundException{Department d=find(departmentId);if(e.getDepartmentId()>0){Department old=departments.get(e.getDepartmentId());if(old!=null)old.removeEmployee(e.getId());}e.setDepartmentId(departmentId);d.addEmployee(e.getId());}
 public Map<String,List<Employee>> groupEmployees(Collection<Employee> employees){return employees.stream().filter(e->departments.containsKey(e.getDepartmentId())).collect(Collectors.groupingBy(e->departments.get(e.getDepartmentId()).getName(),TreeMap::new,Collectors.toList()));}
}
