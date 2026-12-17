
package bank;

import persons.*;
import exceptions.*;



public class Blood_bank {
    public static final int MAX_DONORS=100;
    public static final int MAX_PATIENTS=100;
    public static final int MAX_UNITS_PER_TYPE=200;
    public static final String[] VALID_TYPES={"A+","A-","B+","B-","AB+","AB-","O+","O-"};
    
    private Donor[] donors=new Donor[MAX_DONORS];
    private int donor_count=0;
    
    private Patient[] patients=new Patient[MAX_PATIENTS];
    private int patient_count=0;
    
    private int[] stock= new int [VALID_TYPES.length];
    
    private void istypeValid(String type) throws InvalidBloodTypeException{
        for(String t : VALID_TYPES){
            if(t.equalsIgnoreCase(type)) return;
        }
        throw new InvalidBloodTypeException(type+" is invalid");
    }
    
    private int getbloodIndex(String type){
        for  (int i=0; i<VALID_TYPES.length;i++){
            if(VALID_TYPES[i].equalsIgnoreCase(type))return i;
        
    }
        return -1;
    }
    
    public void addDonor(Donor d, int donatedUnits)throws InvalidBloodTypeException, InputValidationException {
        istypeValid(d.getbloodtype());
        if(donatedUnits<=0) throw new InputValidationException("Invalid Number Of Units");
        if(donor_count>=MAX_DONORS) throw new InputValidationException("Donor limit reached");
        donors[donor_count++]=d;
        if (donatedUnits>0)addtoStock(d.getbloodtype(),donatedUnits);
    }
    public void addPatient(Patient p) throws InvalidBloodTypeException, InputValidationException {
        istypeValid(p.getneeded_bloodtype());
        if (p.getneeded_units()<=0)throw new InputValidationException("units must be >0");
        if(patient_count>=MAX_PATIENTS)throw new InputValidationException("Patient limit reached");
        patients[patient_count++]=p;
    }
    public void addtoStock(String type , int units) throws InputValidationException, InvalidBloodTypeException{
        istypeValid(type);
        if(units<0) throw new InputValidationException("Units cannot be negative");
        int idx=getbloodIndex(type);
        
        stock[idx]+=units;
        System.out.println(units+" units of "+type+" added.");
        System.out.println("Current stock: "+stock[idx]+" units");
        
        if (stock[idx]>MAX_UNITS_PER_TYPE){
            System.out.println("Warning: Stock ex exceeds the recommended limt of "+MAX_UNITS_PER_TYPE);
        }
        
    }
    
    public void fullfillRequest(String type, int units)throws InvalidBloodTypeException, InsufficientBloodException,InputValidationException {
      istypeValid(type);
      if(units<=0)throw new InputValidationException("Units must be >0");
      int idx=getbloodIndex(type);
      if(stock[idx]<units) throw new InsufficientBloodException("available: "+stock[idx]+", requested: "+ units);
      stock[idx]-=units;
        
    }
    public void displayDonors(){
        if(donor_count==0)System.out.println("No donor yet.");
        for(int i=0; i<donor_count;i++) {
            System.out.println(donors[i].display());
        }
            
    }
     public void displayPatients(){
        if(patient_count==0)System.out.println("No patients yet.");
        for(int i=0; i<patient_count;i++) {
            System.out.println(patients[i].display());
        }
            
    }
     public void displayStock(){
         System.out.println("--- Blood Stock ---");
        for(int i=0; i<VALID_TYPES.length;i++) {
            System.out.println(VALID_TYPES[i]+": "+stock[i]+" units");
        }
            
    }
        
        
        
        
        
    
    
}



