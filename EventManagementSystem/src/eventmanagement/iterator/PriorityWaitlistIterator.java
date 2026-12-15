/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.iterator;

import eventmanagement.model.Participant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class PriorityWaitlistIterator implements Iterator<Participant> {

    private final List<Participant> sorted;
    private int position = 0;

    public PriorityWaitlistIterator(List<Participant> source) {
        this.sorted = new ArrayList<>(source);
        Collections.sort(this.sorted, new Comparator<Participant>() {
            @Override
            public int compare(Participant a, Participant b) {
                return Boolean.compare(b.isStaff(), a.isStaff());
            }
        });
    }

    @Override
    public boolean hasNext() {
        return position < sorted.size();
    }

    @Override
    public Participant next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more participants on the waitlist");
        }
        return sorted.get(position++);
    }
}