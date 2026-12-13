/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.model;

public class Registration {
    private final String registrationId;
    private final Participant participant;
    private final Event event;
    
    public Registration(String registrationId,Participant participant,Event event){
        this.registrationId=registrationId;
        this.participant=participant;
        this.event=event;
    }
    
    public String getRegistrationId(){
        return registrationId;
    }
    
    public Participant getParticipant(){
        return participant;
    }
    
    public Event getEvent(){
        return event;
    }
}
