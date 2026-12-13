/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package eventmanagement.observer;
import eventmanagement.model.Event;

public interface EventObserver {
    void update(Event e, String message);
}