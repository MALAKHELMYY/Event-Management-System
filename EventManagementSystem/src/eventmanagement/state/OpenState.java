/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.state;

import eventmanagement.model.Event;
import eventmanagement.model.Participant;


public class OpenState implements EventState{

    @Override
    public void register(Event e, Participant p) {
    }
    @Override
    public void cancel(Event e, Participant p) {
    }

    @Override
    public String getStatusName() {
        return null;
    }
    
}
