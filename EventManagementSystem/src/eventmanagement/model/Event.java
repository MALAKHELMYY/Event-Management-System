/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.model;

import eventmanagement.iterator.Waitlist;
import eventmanagement.observer.EventObserver;
import eventmanagement.state.CancelledState;
import eventmanagement.state.EventState;

import java.util.ArrayList;
import java.util.List;



public class Event {
    private  String id,title,date;
    private  int capacity;
    private List<Registration> registrations;
    private EventState currentState;
    private Waitlist waitlist;
    private List<EventObserver> observers;
    private static int nextId=0;
    
    public Event(String id, String title, String date, int capacity, EventState initialState){
        this.id=id;
        this.title=title;
        this.date=date;
        this.capacity=capacity;
        this.currentState= initialState;
        registrations= new ArrayList<>();
        waitlist= new Waitlist();
        observers = new ArrayList<>();
    }
    
    public String getId(){
        return id;
    }
    
    public String getTitle(){
        return title;
    }
    
    public String getDate(){
        return date;
    }
    
    public int getCapacity(){
        return capacity;
    }
    
    public List<Registration> getRegistrations(){
        return registrations;
    }
    
    public Waitlist getWaitlist(){
        return waitlist;
    }
    
    public void register(Participant p){
        currentState.register(this,p);
    }
    
    public boolean hasSeats(){
        return capacity > registrations.size();
    }
    
    public int getAvailableSeats(){
        int availableSeats= capacity - registrations.size();
        return availableSeats;
    }
    
    public boolean isRegistered(Participant p) {
        for (Registration r : registrations) {
            if (r.getParticipant().equals(p)) return true;
        }
        return false;
    }
    
    public void addRegistration(Participant p){
        String regId= "R"+ nextId++;
        registrations.add(new Registration(regId,p,this));
    }
    
    public void removeRegistration(Participant p){
        for (Registration r : registrations) {
            if (r.getParticipant().equals(p)){
                registrations.remove(r);
                return;
            }
        }
    }
    
    public void changeState(EventState s){
        currentState=s;
    }
    
    public String getStatusName(){
        return currentState.getStatusName();
    }
    
    public void cancel(Participant p){
        currentState.cancel(this, p);
    }
    
    public void cancelEvent() {
        if (currentState instanceof CancelledState) {
            notifyObservers("Event " + title + " is already cancelled");
            return;
        }
        changeState(new CancelledState());
        notifyObservers("Event " + title + " cancelled");
    }
    
    public void attach(EventObserver o){
        observers.add(o);
    }
    
    public void detach(EventObserver o){
        observers.remove(o);
    }
    
    public void notifyObservers(String message){
        for (EventObserver o: observers){
            o.update(this, message);
        }
    }
    
}
