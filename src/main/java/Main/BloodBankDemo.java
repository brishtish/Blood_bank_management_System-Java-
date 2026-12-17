
package Main;


//package BloodBankDemo;
import java.util.Scanner;
import persons.*;
import bank.*;
import utils.*;
import exceptions.*;



public class BloodBankDemo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Blood_bank bank= new Blood_bank();
        StockMonitor monitor = new StockMonitor(bank);
        monitor. setDaemon(true);
        monitor.start();
    
    
    boolean running = true;
    while(running)
    { System.out.println("\n==Blood Bank Menu==");
     System.out.println("1. Add Donor");
    System.out.println("2. Add Patient Request");
    System.out.println("3. Fulfill Request");
    System.out.println("4. View Donors");
    System.out.println("5. View Patients");
    System.out.println("6. View Stock");
    System.out.println("0. Exit");
    
    
    System.out.println("choose: ");
   int choice= sc.nextInt();
     sc.nextLine();
       

try{switch(choice)
    {
    case 1: {
    System.out.println("Name: ");
    String name=sc.nextLine();
    
    System.out.println("Age: ");
    int age= sc.nextInt();
    sc.nextLine();
    System.out.println("Phone: ");
    String phone=sc.nextLine();
    
    System.out.println("Blood Type: ");
    String type= sc.nextLine();
    
    
    System.out.println("Units Donated Now: ");
    int units= sc.nextInt();
    sc.nextLine();
    
    Donor d= new Donor(name,age,type,phone);
    bank.addDonor (d,units);
    
     WorkerThread t= new WorkerThread("Donation Task for "+name);
     t.start();
     try{
         t.join();
     }catch(InterruptedException e){
         System.out.println("Work was Interrupted.");
     }
     break;
     
}
    
    
    case 2:{
         System.out.println("Name: ");
    String name=sc.nextLine();
    
    System.out.println("Age: ");
    int age= sc.nextInt();
    sc.nextLine();
    
    System.out.println("Needed Blood Type: ");
    String type= sc.nextLine();
    
    System.out.println("Units Needed: ");
    int units= sc.nextInt();
    sc.nextLine();
    
    Patient p= new Patient (name, age, type, units);
    bank.addPatient(p);
    
     WorkerThread t= new WorkerThread("Patient Request Task for "+name);
     t.start();
      try{
         t.join();
     }catch(InterruptedException e){
         System.out.println("Work was Interrupted.");
     }
     break;
}
    
    case 3: {
         System.out.println("Blood Type: ");
    String type= sc.nextLine();
    
    System.out.println("Units ");
    int units= sc.nextInt();
    sc.nextLine();
    
     bank.fullfillRequest(type,units);
     
     WorkerThread t= new WorkerThread("Request Fulfillment Task for "+ type);
     t.start();
      try{
         t.join();
     }catch(InterruptedException e){
         System.out.println("Work was Interrupted.");
     }
     break;
      
}
    case 4: bank.displayDonors();
    break;
    
    case 5: bank.displayPatients();
    break;
    
    case 6: bank.displayStock();
    break;
    
    case 0: running= false;
    System.out.println("Exiting..");
    break;
    
    default: System.out.println("Invalid choice!");
    
}
    
}
catch( InvalidBloodTypeException | InsufficientBloodException |InputValidationException  e)
    { System.out.println("Error: " + e.getMessage());
}
}
    sc.close();
    }
}

