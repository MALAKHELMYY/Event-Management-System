/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.model;
import eventmanagement.strategy.RegistrationPolicy;

public class Participant {
    private final String id;
    private final String name;
    private final String email;
    private final boolean staff;
    private final RegistrationPolicy policy;
    
    public Participant(String id,String name,String email,boolean staff,RegistrationPolicy policy){
        this.id=id;
        this.name=name;
        this.email=email;
        this.staff=staff;
        this.policy=policy;
    }
    
    public RegistrationPolicy getPolicy(){
        return policy;
    }
    
    public String getId(){
        return id;
    }
    
    public String getName(){
        return name;
    }
    
    public String getEmail(){
        return email;
    }
    
    public boolean isStaff(){
        return staff;
    }
   
}
