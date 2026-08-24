package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.exception.InvalidTicketIdException;
import com.example.demo.exception.SeatAlreadyBookedException;
import com.example.demo.exception.TicketNotFoundException;
import com.example.demo.model.Ticket;

@Service
public class TicketService {

    private List<Ticket> tickets = new ArrayList<>(
            List.of(
                    new Ticket(
                            101,
                            "Pushpa 2",
                            "Rahul",
                            "A1",
                            250.0
                    ),

                    new Ticket(
                            102,
                            "Kalki 2898 AD",
                            "Priya",
                            "A2",
                            300.0
                    ),

                    new Ticket(
                            103,
                            "Pushpa 2",
                            "Arun",
                            "A3",
                            250.0
                    ),

                    new Ticket(
                            104,
                            "Devara",
                            "Sneha",
                            "B1",
                            280.0
                    ),

                    new Ticket(
                            105,
                            "Kalki 2898 AD",
                            "Kiran",
                            "B2",
                            300.0
                    ),

                    new Ticket(
                            106,
                            "Game Changer",
                            "Pooja",
                            "B3",
                            220.0
                    ),

                    new Ticket(
                            107,
                            "Pushpa 2",
                            "Vijay",
                            "C1",
                            250.0
                    ),

                    new Ticket(
                            108,
                            "Devara",
                            "Anjali",
                            "C2",
                            280.0
                    ),

                    new Ticket(
                            109,
                            "Game Changer",
                            "Ravi",
                            "C3",
                            220.0
                    ),

                    new Ticket(
                            110,
                            "Kalki 2898 AD",
                            "Meena",
                            "D1",
                            300.0
                    )
            )
    );

    private int ticketId = 110;


    // Validate ticket ID
    private void validateTicketId(int id) {

        if (id <= 0) {
            throw new InvalidTicketIdException(
                    "Ticket ID must be greater than 0"
            );
        }
    }


    // Book a new ticket
    public Ticket bookTicket(Ticket ticket) {

        boolean seatBooked = tickets.stream()
                .anyMatch(t ->
                        t.getMovieName()
                                .equalsIgnoreCase(ticket.getMovieName())
                        &&
                        t.getSeatNumber()
                                .equalsIgnoreCase(ticket.getSeatNumber())
                );

        if (seatBooked) {
            throw new SeatAlreadyBookedException(
                    "Seat " + ticket.getSeatNumber()
                    + " is already booked for movie : "
                    + ticket.getMovieName()
            );
        }

        ticket.setTicketId(++ticketId);

        tickets.add(ticket);

        return ticket;
    }


    // Get all tickets
    public List<Ticket> getAllTickets() {

        return tickets;
    }


    // Get ticket by ID
    public Ticket getTicketById(int id) {

        validateTicketId(id);

        return tickets.stream()
                .filter(ticket -> ticket.getTicketId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new TicketNotFoundException(
                                "Ticket not found with ID : " + id
                        )
                );
    }


    // Get total ticket count
    public int getTicketCount() {

        return tickets.size();
    }


    // Check whether ticket exists
    public boolean ticketExists(int id) {

        validateTicketId(id);

        return tickets.stream()
                .anyMatch(ticket -> ticket.getTicketId() == id);
    }


    // Cancel a ticket
    public String cancelTicket(int id) {

        Ticket ticket = getTicketById(id);

        tickets.remove(ticket);

        return "Ticket cancelled successfully";
    }


    // Search tickets by movie name
    public List<Ticket> getTicketsByMovieName(String movieName) {

        List<Ticket> result = tickets.stream()
                .filter(ticket ->
                        ticket.getMovieName()
                                .equalsIgnoreCase(movieName))
                .toList();

        if (result.isEmpty()) {
            throw new TicketNotFoundException(
                    "No tickets found for movie : " + movieName
            );
        }

        return result;
    }


    // Search tickets by customer name
    public List<Ticket> getTicketsByCustomerName(String customerName) {

        List<Ticket> result = tickets.stream()
                .filter(ticket ->
                        ticket.getCustomerName()
                                .equalsIgnoreCase(customerName))
                .toList();

        if (result.isEmpty()) {
            throw new TicketNotFoundException(
                    "No tickets found for customer : " + customerName
            );
        }

        return result;
    }


    // Find tickets above a particular price
    public List<Ticket> getTicketsAbovePrice(double price) {

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative"
            );
        }

        List<Ticket> result = tickets.stream()
                .filter(ticket ->
                        ticket.getTicketPrice() > price)
                .toList();

        if (result.isEmpty()) {
            throw new TicketNotFoundException(
                    "No tickets found above price : " + price
            );
        }

        return result;
    }


    // Sort tickets by price
    public List<Ticket> sortTicketsByPrice() {

        return tickets.stream()
                .sorted((t1, t2) ->
                        Double.compare(
                                t1.getTicketPrice(),
                                t2.getTicketPrice()
                        )
                )
                .toList();
    }
}