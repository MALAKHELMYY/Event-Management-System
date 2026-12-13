/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package eventmanagement.strategy;

import eventmanagement.model.Event;

public interface RegistrationPolicy {
    boolean isEligible(Event e);
    int getPriority();
    String getName();
}
