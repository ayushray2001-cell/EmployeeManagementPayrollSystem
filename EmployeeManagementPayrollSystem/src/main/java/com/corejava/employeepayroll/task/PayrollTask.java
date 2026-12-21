package com.corejava.employeepayroll.task;
import com.corejava.employeepayroll.model.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
public class PayrollTask implements Callable<PayrollResult> {
 private final Employee employee; private final ConcurrentMap<Integer,PayrollResult> results; private final AtomicInteger ids;
 public PayrollTask(Employee e,ConcurrentMap<Integer,PayrollResult> results,AtomicInteger ids){employee=e;this.results=results;this.ids=ids;}
 @Override public PayrollResult call() throws Exception {
   if(!employee.isActive())throw new IllegalStateException("Inactive employee cannot be paid.");
   PayrollResult r=new PayrollResult(ids.incrementAndGet(),employee,PayrollResult.Status.COMPLETED,"Processed by "+Thread.currentThread().getName());
   results.put(employee.getId(),r);return r;
 }
}
