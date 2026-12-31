package org.example.library;

import java.util.ArrayList;

public class Reader {

    static int counter = 0;

    int id;
    String name;
    ArrayList<Book> borrowedBooks;

    public Reader(String name, ArrayList<Book> borrowedBooks){
        this.id = counter++;
        this.name = name;
        this.borrowedBooks = borrowedBooks;
    }
}
