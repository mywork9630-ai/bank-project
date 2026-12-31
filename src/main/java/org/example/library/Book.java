package org.example.library;

import java.lang.reflect.Constructor;

public class Book {
    static int counter = 0;
    int id;
    String title;
    String author;
    int year;
    boolean isAvailable;

    public Book(String title, String author, int year, boolean isAvailable){
        this.id = counter++;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = isAvailable;
    }

    public String toString(){
        return "id "+id+"title "+title+ "author "+author+"year "+year+"is available: "+isAvailable;
    }

}
