package org.example.cinema;

public class Ticket {

    static int counter = 0;

    int id;
    Session session;
    int place;

    public Ticket(Session session, int place){
        this.id = counter++;
        this.session = session;
        this.place = place;
    }
    public String toString(){
        return "id: "+id+"session: "+session+"place: "+place;
    }
}
