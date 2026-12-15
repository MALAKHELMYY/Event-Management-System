/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.iterator;

import eventmanagement.model.Participant;
import java.util.Iterator;

public class WaitlistDemo {

    public static void main(String[] args) {
        Waitlist waitlist = new Waitlist();

        Participant ali  = new Participant("P1", "Ali",     "ali@mail.com",  false, null);
        Participant sara = new Participant("P2", "Sara",    "sara@mail.com", false, null);
        Participant omar = new Participant("P3", "Dr Omar", "omar@mail.com", true,  null);
        Participant mona = new Participant("P4", "Dr Mona", "mona@mail.com", true,  null);

        System.out.println("=== Arrival order ===");
        waitlist.add(ali);
        waitlist.add(sara);
        waitlist.add(omar);
        waitlist.add(mona);
        System.out.println("Ali, Sara, Dr Omar, Dr Mona");

        System.out.println("\n=== Iterator order (staff first) ===");
        for (Participant p : waitlist) {
            System.out.println(p.getName() + (p.isStaff() ? " [Staff]" : " [Student]"));
        }

        System.out.println("\n=== Next to get a seat ===");
        Iterator<Participant> it = waitlist.iterator();
        Participant next = it.next();
        waitlist.remove(next);
        System.out.println("Promoted: " + next.getName());
        System.out.println("Remaining on waitlist: " + waitlist.size());

        System.out.println("\n=== Duplicate check ===");
        try {
            waitlist.add(ali);
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}