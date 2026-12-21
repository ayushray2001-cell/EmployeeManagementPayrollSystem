package com.corejava.employeepayroll.manager;
import com.corejava.employeepayroll.model.*;
import com.corejava.employeepayroll.task.PayrollTask;
import com.corejava.employeepayroll.exception.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
public class PayrollManager implements AutoCloseable {
 private final Queue<Employee> queue=new ArrayDeque<>();
 private final List<PayrollResult> history=Collections.synchronizedList(new ArrayList<>());
 private final Map<Integer,PayrollResult> byEmployee=new HashMap<>();
 private final ConcurrentMap<Integer,PayrollResult> concurrentResults=new ConcurrentHashMap<>();
 private final AtomicInteger payrollIds=new AtomicInteger(1000);
 private final ExecutorService executor=Executors.newFixedThreadPool(Math.max(2,Runtime.getRuntime().availableProcessors()));
 private int unsafeCounter=0; private int safeCounter=0;
 public synchronized void enqueue(Employee e){queue.offer(e);}
 public synchronized List<Employee> pending(){return new ArrayList<>(queue);}
 public synchronized Employee peek(){return queue.peek();}
 public PayrollResult processNext()throws PayrollProcessingException{Employee e;synchronized(this){e=queue.poll();}if(e==null)throw new PayrollProcessingException("Payroll queue is empty.");try{PayrollResult r=new PayrollResult(payrollIds.incrementAndGet(),e,e.isActive()?PayrollResult.Status.COMPLETED:PayrollResult.Status.FAILED,e.isActive()?"Processed":"Inactive employee");if(!e.isActive())throw new IllegalStateException("Inactive employee cannot be paid.");record(r);return r;}catch(Exception ex){throw new PayrollProcessingException("Could not process employee "+e.getId(),ex);}}
 private synchronized void record(PayrollResult r){history.add(r);byEmployee.put(r.getEmployeeId(),r);concurrentResults.put(r.getEmployeeId(),r);}
 public List<PayrollResult> history(){synchronized(history){return new ArrayList<>(history);}}
 public Optional<PayrollResult> findByEmployee(int id){return Optional.ofNullable(concurrentResults.get(id));}
 public List<PayrollResult> bulkProcess(Collection<Employee> employees)throws PayrollProcessingException{
   List<Future<PayrollResult>> futures=new ArrayList<>();for(Employee e:employees)futures.add(executor.submit(new PayrollTask(e,concurrentResults,payrollIds)));
   List<PayrollResult> output=new ArrayList<>();
   for(int i=0;i<futures.size();i++){try{PayrollResult r=futures.get(i).get();output.add(r);record(r);}catch(InterruptedException ex){Thread.currentThread().interrupt();throw new PayrollProcessingException("Bulk payroll interrupted.",ex);}catch(ExecutionException ex){Employee e=new ArrayList<>(employees).get(i);PayrollResult failed=new PayrollResult(payrollIds.incrementAndGet(),e,PayrollResult.Status.FAILED,ex.getCause().getMessage());record(failed);output.add(failed);}}
   return output;
 }
 public Map<String,Long> countsByStatus(){Map<String,Long> m=new TreeMap<>();for(PayrollResult r:history())m.merge(r.getStatus().name(),1L,Long::sum);return m;}
 public synchronized int demonstrateUnsafeCounter(int increments){unsafeCounter=0;List<Thread> ts=new ArrayList<>();for(int i=0;i<4;i++){Thread t=new Thread(()->{for(int j=0;j<increments;j++)unsafeCounter++;});ts.add(t);t.start();}for(Thread t:ts)try{t.join();}catch(InterruptedException e){Thread.currentThread().interrupt();}return unsafeCounter;}
 public int demonstrateSafeCounter(int increments){safeCounter=0;List<Thread> ts=new ArrayList<>();for(int i=0;i<4;i++){Thread t=new Thread(()->{for(int j=0;j<increments;j++)synchronized(this){safeCounter++;}});ts.add(t);t.start();}for(Thread t:ts)try{t.join();}catch(InterruptedException e){Thread.currentThread().interrupt();}return safeCounter;}
 @Override public void close(){executor.shutdown();try{if(!executor.awaitTermination(5,TimeUnit.SECONDS))executor.shutdownNow();}catch(InterruptedException e){executor.shutdownNow();Thread.currentThread().interrupt();}}
}
