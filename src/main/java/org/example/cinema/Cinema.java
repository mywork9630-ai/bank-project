package org.example.cinema;

import org.example.library.Util;

import java.util.ArrayList;
import java.util.List;

public class Cinema {

    static ArrayList<Movie> movies = new ArrayList<>(List.of(
            new Movie("Interstellar", "Sci-Fi", 169, 12),
            new Movie("The Matrix", "Action", 136, 16),
            new Movie("Inception", "Thriller", 148, 12),
            new Movie("Titanic", "Drama", 195, 12),
            new Movie("Avatar", "Fantasy", 162, 12)
    ));

    static ArrayList<Session> sessions = new ArrayList<>(List.of(
            new Session(movies.get(0), "14:00", 150, new ArrayList<>(), 30),
            new Session(movies.get(0), "19:00", 180, new ArrayList<>(List.of(1, 3, 13)), 30),
            new Session(movies.get(1), "16:00", 120, new ArrayList<>(), 25),
            new Session(movies.get(2), "18:30", 140, new ArrayList<>(), 35),
            new Session(movies.get(3), "20:00", 100, new ArrayList<>(), 40),
            new Session(movies.get(4), "15:30", 160, new ArrayList<>(), 30)
    ));

    static ArrayList<Customer> customers = new ArrayList<>(List.of(
            new Customer("vova",new ArrayList<>(List.of())),
            new Customer("petro",new ArrayList<>(List.of()))
    ));

    static void main() {
        while(true){
            IO.println("========== JAVA CINEMA ==========");
            IO.println("1. Переглянути фільми");
            IO.println("2. Переглянути сеанси");
            IO.println("3. Зареєструвати клієнта");
            IO.println("4. Купити квиток");
            IO.println("5. Скасувати квиток");
            IO.println("6. Переглянути мої квитки");
            IO.println("7. Переглянути вільні місця");
            IO.println("8. Статистика кінотеатру");
            IO.println("9. Вийти");
            IO.println("=================================");
            int option = Util.scanInt("your choise: ");
            if(option == 1) viewAllMovies();
            if(option == 2) viewAllSessions();
            if(option == 3) registerCustomer();
            if(option == 4) buyTicket();
            if(option == 5) cancelTicket();
            if(option == 6) viewMyTickets();
            if(option == 7) viewAvailableSeats();
            if(option == 8) cinemaStats();
            if(option == 9) return;
        }
    }

    public static void viewAllMovies(){
        for(Movie e: movies) IO.println(e);
    }

    public static void viewAllSessions(){
        for(Session e: sessions) IO.println(e);
    }

    public static void registerCustomer(){
        String name = Util.scanStr("enter your name: ");
        customers.add(new Customer(name, new ArrayList<>()));
    }

    public static void buyTicket(){
        int count = 0;
        int customerId = Util.scanInt("enter your id: ");
        while(getCustomerById(customerId) == null){
            customerId = Util.scanInt("wrong id, enter again: ");
        }
        int sessionId = Util.scanInt("enter session id: ");
        while(getSessionById(sessionId) == null){
            sessionId = Util.scanInt("wrong id, enter again: ");
        }
        for(Ticket e: getCustomerById(customerId).tickets){
            if(e.session.equals(getSessionById(sessionId))){
                count++;
            }
        }
        if(count > 4) return;
        for(int i = 1; i <= getSessionById(sessionId).totalSeats; i++){
            if(!(getSessionById(sessionId).occupiedSeats.contains(i))) IO.println("free seats: "+i+", ");
        }
        int chosenSeat = Util.scanInt("enter number of seat you want to take: ");
        while(chosenSeat < 0 || chosenSeat > getSessionById(sessionId).totalSeats
                || getSessionById(sessionId).occupiedSeats.contains(chosenSeat)){
            chosenSeat = Util.scanInt("wrong place, enter again: ");
        }
        getCustomerById(customerId).tickets.add(new Ticket(getSessionById(sessionId), chosenSeat));
        getSessionById(sessionId).occupiedSeats.add(chosenSeat);
    }

    public static void cancelTicket(){
        int customerId = Util.scanInt("enter your id: ");
        while(getCustomerById(customerId) == null){
            customerId = Util.scanInt("wrong id, enter again: ");
        }
        int ticketId = Util.scanInt("enter id of ticket you want to cancel: ");
        for(Ticket e: getCustomerById(customerId).tickets){
            if(e.id == ticketId){
                getCustomerById(customerId).tickets.remove(ticketId);
                IO.println("successfully removed");
                return;
            }
        }
        IO.println("ticket not found, wrong id");
    }

    public static void viewMyTickets (){
        int customerId = Util.scanInt("enter your id: ");
        while(getCustomerById(customerId) == null){
            customerId = Util.scanInt("wrong id, enter again: ");
        }
        IO.println(getCustomerById(customerId).tickets);
    }

    public static void viewAvailableSeats(){
        int sessionId = Util.scanInt("enter session id: ");
        while(getSessionById(sessionId) == null){
            sessionId = Util.scanInt("wrong id, enter again: ");
        }
        for(int i = 1; i <= getSessionById(sessionId).totalSeats; i++){
            if(!(getSessionById(sessionId).occupiedSeats.contains(i))) IO.println("free seats: "+i+", ");
        }
    }

    public static void cinemaStats(){
        int soldTickets = 0;
        int freeSeats = 0;
        int totalIncome = 0;
        for(Session e: sessions){
            soldTickets += e.occupiedSeats.size();
        }
        for(Session i: sessions){
            freeSeats += i.totalSeats - i.occupiedSeats.size();
        }
        for(Session j: sessions){
            totalIncome += j.ticketPrice * j.occupiedSeats.size();
        }
        IO.println("all movies: ");
        viewAllMovies();
        IO.println("all sessions: ");
        viewAllSessions();
        IO.println("sold tickets: ");
        IO.println("all sold tickets: "+soldTickets);
        IO.println("all free seats");
        IO.println("all free seats: "+freeSeats);
        IO.println("total income");
        IO.println("total income: "+totalIncome);
    }

    public static Movie getMovieById(int id){
        for(Movie e: movies) if(id == e.id) return e;
        return null;
    }

    public static Session getSessionById(int id){
        for(Session e: sessions) if(id == e.id) return e;
        return null;
    }

    public static Customer getCustomerById(int id){
        for(Customer e: customers) if(id == e.id) return e;
        return null;
    }
}
