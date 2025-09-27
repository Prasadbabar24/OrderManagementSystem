package Assignment;

// Custom Exceptions

import java.util.Scanner;

class InsufficientTicketsException extends Exception {
    public InsufficientTicketsException(String message) {
        super(message);
    }
}

class InvalidEventException extends Exception {
    public InvalidEventException(String message) {
        super(message);
    }
}

class BookingNotFoundException extends Exception {
    public BookingNotFoundException(String message) {
        super(message);
    }
}

// Event Class with Getters and Setters

class Event {
    private int eventId;
    private String eventName;
    private int availableTickets;

    public Event(int eventId, String eventName, int availableTickets) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.availableTickets = availableTickets;
    }

    // Getters
    public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    // Setters
    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public void bookTickets(int numberOfTickets) throws InsufficientTicketsException {
        if (numberOfTickets > availableTickets) {
            throw new InsufficientTicketsException("Not enough tickets available!");
        }
        setAvailableTickets(availableTickets - numberOfTickets);
        System.out.println(numberOfTickets + " ticket(s) booked for " + getEventName());
    }

    public void cancelBooking(int numberOfTickets) throws BookingNotFoundException {
        if (numberOfTickets <= 0) {
            throw new BookingNotFoundException("No booking found to cancel!");
        }
        setAvailableTickets(availableTickets + numberOfTickets);
        System.out.println(numberOfTickets + " ticket(s) cancelled for " + getEventName());
    }

    @Override
    public String toString() {
        return "Events : { " +
                " eventId = " + eventId +
                ",  eventName = ' " + eventName + '\'' +
                ",  availableTickets = " + availableTickets +
                '}';
    }
}

// Main Class

public class TicketBookingSystem {
    public static void main(String[] args) {
        System.out.println(" WelCome to Ticket Booking System ");
        System.out.println();
        // Creating Events
        Event event1 = new Event(1, "Concert", 50);
        Event event2 = new Event(2, "Movie", 30);

        System.out.println(" Available Events for Ticket Booking : ");
        System.out.println(event1);
        System.out.println(event2);
        System.out.println();


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Event Id for Booking :"  );
        int id= sc.nextInt();
        System.out.println(id);
        switch (id){
            case 1:
                int mid= event1.getEventId();
                System.out.println("enter no of tickets :"+mid);
                int tb= sc.nextInt();


        }

        try {
            System.out.println("Booking 5 tickets for Concert...");
            event1.bookTickets(5);

            System.out.println("Canceling 2 tickets for Concert...");
            event1.cancelBooking(2);

            System.out.println("Booking 60 tickets for Movie...");
            event2.bookTickets(60); // Will throw exception

        } catch (InsufficientTicketsException e) {
            System.out.println("Booking Error: " + e.getMessage());

        } catch (BookingNotFoundException e) {
            System.out.println("Cancellation Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Other Error: " + e.getMessage());

        } finally {
            System.out.println("Booking operation completed.\n");
        }

        System.out.println("Concert Tickets Left: " + event1.getAvailableTickets());
        System.out.println("Movie Tickets Left: " + event2.getAvailableTickets());

        // Invalid Event ID check
        try {
            int eventId = 99;
            if (eventId != event1.getEventId() && eventId != event2.getEventId()) {
                throw new InvalidEventException("Invalid event ID: " + eventId);
            }
        } catch (InvalidEventException e) {
            System.out.println("Event Error: " + e.getMessage());
        }
    }
}
