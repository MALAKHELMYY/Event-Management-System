/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package eventmanagement.state;
 import eventmanagement.model.Event; 
 import eventmanagement.model.Participant;

public interface EventState {
    void register(Event e, Participant p);
    void cancel(Event e, Participant p);
    String getStatusName();
}
