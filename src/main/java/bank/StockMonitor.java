
package bank;


public class StockMonitor extends Thread {
    private Blood_bank bank;
    private boolean running=true;
    
    public StockMonitor(Blood_bank bank){
        this.bank=bank;
    }
    
    
    @Override
    public void run(){
        while(running){
            try{
                Thread.sleep(20000);
                System.out.println("\n-----Stock Monitor-----");
                bank.displayStock();
                System.out.println("----------------------\n");
                
            }
            catch(InterruptedException e){
                System.out.println("Stock Monitor Interrupted.");
            }
        }
    }
}
