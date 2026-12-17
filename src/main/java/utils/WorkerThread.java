
package utils;

public class WorkerThread extends Thread{
    private String task;
    public WorkerThread(String task){
        this.task=task;
    }
    @Override
    public void run(){
        try{
            System.out.println(task+" started...");
            Thread.sleep(1000);
            System.out.println(task+" completed!");
            
        }catch(InterruptedException e){
            System.out.println(task+" is Interrupted!");
        }
    }
}
