package org.example.cinema;

public class Movie {

    static int counter = 0;

    int id;
    String title;
    String genre;
    int duration;
    int ageLimit;

    public Movie(String title, String genre, int duration, int ageLimit){
        this.id = counter++;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.ageLimit = ageLimit;
    }

    public String toString(){
        return "id: "+id+", title: "+title+ ", genre: "+genre+", duration: "+duration+", age limit: "+ageLimit;
    }

}
