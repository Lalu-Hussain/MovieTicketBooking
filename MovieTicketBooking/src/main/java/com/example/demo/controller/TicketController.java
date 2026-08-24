package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Ticket;
import com.example.demo.service.TicketService;

import jakarta.validation.Valid;

@RestController
public class TicketController {

    @Autowired
    TicketService service;


    // Book a new ticket
    @PostMapping("/tickets")
    public Ticket bookTicket(
            @Valid @RequestBody Ticket ticket) {

        return service.bookTicket(ticket);
    }


    // Get all tickets
    @GetMapping("/tickets")
    public List<Ticket> getAllTickets() {

        return service.getAllTickets();
    }


    // Get ticket by ID
    @GetMapping("/tickets/{id}")
    public Ticket getTicketById(
            @PathVariable int id) {

        return service.getTicketById(id);
    }


    // Get total number of tickets
    @GetMapping("/tickets/count")
    public int getTicketCount() {

        return service.getTicketCount();
    }


    // Check whether ticket exists
    @GetMapping("/tickets/exists/{id}")
    public boolean ticketExists(
            @PathVariable int id) {

        return service.ticketExists(id);
    }


    // Cancel a ticket
    @DeleteMapping("/tickets/{id}")
    public String cancelTicket(
            @PathVariable int id) {

        return service.cancelTicket(id);
    }


    // Search tickets by movie name
    @GetMapping("/tickets/movie/{movieName}")
    public List<Ticket> getTicketsByMovieName(
            @PathVariable String movieName) {

        return service.getTicketsByMovieName(movieName);
    }


    // Search tickets by customer name
    @GetMapping("/tickets/customer/{customerName}")
    public List<Ticket> getTicketsByCustomerName(
            @PathVariable String customerName) {

        return service.getTicketsByCustomerName(customerName);
    }


    // Search tickets above a particular price
    @GetMapping("/tickets/price/above/{price}")
    public List<Ticket> getTicketsAbovePrice(
            @PathVariable double price) {

        return service.getTicketsAbovePrice(price);
    }


    // Sort tickets by price
    @GetMapping("/tickets/sort/price")
    public List<Ticket> sortTicketsByPrice() {

        return service.sortTicketsByPrice();
    }
}