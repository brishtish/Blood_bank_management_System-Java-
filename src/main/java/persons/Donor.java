
package persons;



public class Donor extends Person {
    private String bloodtype;
    private String phone;
    public Donor (String name, int age, String bloodtype, String phone){
         super(name,age);
         this.bloodtype=bloodtype;
         this.phone=phone;
    
    }
     
public String getbloodtype(){
return bloodtype;
}
public void setbloodtype(String type){
this.bloodtype=type;
}

public String getphone(){
return phone;
} 
public void setphone(String phone){
this.phone=phone;
}
    @Override
    public String display(){
    return "[Donor] " +getname()+", age "+getage()+", Blood: "+ bloodtype+", phone: "+phone;
}

}



   