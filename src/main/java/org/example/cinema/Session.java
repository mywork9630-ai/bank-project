package org.example.cinema;

import java.util.ArrayList;
import java.util.Objects;

public class Session {

    static int counter = 0;

    int id;
    Movie movie;
    String time;
    double ticketPrice;
    ArrayList<Integer> occupiedSeats;
    int totalSeats;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Session session = (Session) o;
        return id == session.id && Double.compare(ticketPrice, session.ticketPrice) == 0 && totalSeats == session.totalSeats && Objects.equals(movie, session.movie) && Objects.equals(time, session.time) && Objects.equals(occupiedSeats, session.occupiedSeats);
    }

    public Session(Movie movie, String time, double ticketPrice,
                   ArrayList<Integer> occupiedSeats, int totalSeats){
        this.id = counter++;
        this.movie = movie;
        this.time = time;
        this.ticketPrice = ticketPrice;
        this.occupiedSeats = occupiedSeats;
        this.totalSeats = totalSeats;
    }

    public String toString(){
        return "id: "+id+", movie: "+movie+", time: "+time+", ticketPrice: "+ticketPrice+", occupied seats: "+occupiedSeats+", total seats: "+totalSeats;
    }
}
