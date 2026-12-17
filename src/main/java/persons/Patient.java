
package persons;


public class Patient extends Person {

    private String needed_bloodtype;
    
    private int needed_units;
    
    public Patient (String name, int age, String needed_bloodtype, int needed_units ){
        super(name, age);
        this.needed_bloodtype=needed_bloodtype;
        this.needed_units=needed_units;
        
    }
    public String getneeded_bloodtype(){
        return needed_bloodtype;
   }
    public int getneeded_units(){
        return needed_units;
    }
    
    public void setneeded_bloodtype(String type){
        this.needed_bloodtype=type;
    }
    public void setneeded_units(int units){
        this.needed_units=units;
    }
    
    @Override
    public String display(){
    return "[Patient] " +getname()+", age "+getage()+", Needs "+ needed_units+" units of "+needed_bloodtype;
}

}



