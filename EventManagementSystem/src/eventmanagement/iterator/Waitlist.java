/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.iterator;

import eventmanagement.model.Participant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Waitlist implements Iterable<Participant> {

    private final List<Participant> entries = new ArrayList<>();

    public void add(Participant p) {
        if (p == null) {
            throw new IllegalArgumentException("Participant cannot be null");
        }
        if (entries.contains(p)) {
            throw new IllegalStateException(p.getName() + " is already on the waitlist");
        }
        entries.add(p);
    }

    public boolean remove(Participant p) {
        return entries.remove(p);
    }

    public boolean contains(Participant p) {
        return entries.contains(p);
    }

    public boolean isEmpty() {
        return entries.isEmpty();
    }

    public int size() {
        return entries.size();
    }

    @Override
    public Iterator<Participant> iterator() {
        return new PriorityWaitlistIterator(entries);
    }
}

