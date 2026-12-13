/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class EventCatalog {
   private  final Map<String,Event> events = new LinkedHashMap<>();
   private final Map<String,Participant> participants = new LinkedHashMap<>();
    
    public void addEvent(Event e){
        events.put(e.getId(), e);
    }
    
    public Event getEvent(String id){
        return events.get(id);
    }
    
    public List<Event> getAllEvents(){
        return new ArrayList<>(events.values());
    }
    
    public void addParticipant(Participant p){
        participants.put(p.getId(), p);
    }
    
    public Participant getParticipant(String id){
        return participants.get(id);
    }
    
    public List<Participant> getAllParticipants(){
        return new ArrayList<>(participants.values());
    }
}
