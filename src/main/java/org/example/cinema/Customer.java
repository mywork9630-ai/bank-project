package org.example.cinema;

import java.util.ArrayList;

public class Customer {

    static int counter = 0;

    int id;
    String name;
    ArrayList<Ticket> tickets;

    public Customer(String name, ArrayList<Ticket> tickets){
        this.id = counter++;
        this.name = name;
        this.tickets = tickets;
    }
}
