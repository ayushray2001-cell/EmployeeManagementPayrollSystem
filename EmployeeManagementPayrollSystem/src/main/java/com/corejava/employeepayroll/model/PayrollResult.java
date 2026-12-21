package com.corejava.employeepayroll.model;
import java.time.LocalDateTime;
public class PayrollResult {
    public enum Status { PENDING, PROCESSING, COMPLETED, FAILED }
    private final int payrollId, employeeId; private final String employeeName, payBasis;
    private final double gross, deductions, net; private volatile Status status; private final LocalDateTime processedAt; private final String message;
    public PayrollResult(int payrollId,Employee e,Status status,String message){
        this.payrollId=payrollId;employeeId=e.getId();employeeName=e.getName();payBasis=e.getEmployeeType();
        gross=e.calculateGrossSalary();deductions=e.calculateDeductions();net=gross-deductions;this.status=status;this.message=message;processedAt=LocalDateTime.now();
    }
    public int getPayrollId(){return payrollId;} public int getEmployeeId(){return employeeId;} public String getEmployeeName(){return employeeName;}
    public String getPayBasis(){return payBasis;} public double getGross(){return gross;} public double getDeductions(){return deductions;}
    public double getNet(){return net;} public Status getStatus(){return status;} public void setStatus(Status s){status=s;}
    public LocalDateTime getProcessedAt(){return processedAt;} public String getMessage(){return message;}
    @Override public String toString(){return String.format("Payroll #%d | Emp %d %-18s | %s | Gross %.2f | Deductions %.2f | Net %.2f | %s | %s",payrollId,employeeId,employeeName,payBasis,gross,deductions,net,status,message);}
}
