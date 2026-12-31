package org.example.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList<>(List.of(
            new Book( "harrypotter", "volodya", 2010, true),
            new Book( "kapustochka", "petryk", 2002, true),
            new Book( "hamam", "abdulhalab", 1998, false)
    ));
    static ArrayList<Reader> readers = new ArrayList<>(List.of(
            new Reader( "volodya", null),
            new Reader( "petro", null),
            new Reader( "dasha", null)
    ));


    public void main(){
        int a;
        while (true){
            IO.println("========== БІБЛІОТЕКА ==========");
            IO.println("1. Переглянути всі книги");
            IO.println("2. Знайти книгу");
            IO.println("3. Зареєструвати читача");
            IO.println("4. Взяти книгу");
            IO.println("5. Повернути книгу");
            IO.println("6. Переглянути книги читача");
            IO.println("7. Переглянути доступні книги");
            IO.println("8. Вийти");
            IO.println("===============================");
            IO.println("Ваш вибір:");
            a = scanner.nextInt();
            if(a == 1) viewAllBooks();
            if(a == 2) findBook();
            if(a == 3) register();
            if(a == 4) borrowBook();
            if(a == 5) returnBook();
            if(a == 6) viewUserBooks();
            if(a == 7) viewAllAvailableBooks();
            if(a == 8) return;
        }
    }

    public static void viewAllBooks(){
        for(Book e: books) IO.println(e);
    }

    public static void viewUserBooks(){
        int userId = Util.scanInt("enter your id: ");
        while(getReaderById(userId) == null){
            userId = Util.scanInt("wrong id, enter again: ");
        }
        IO.println("borrowed books:");
        for(Book e: getReaderById(userId).borrowedBooks) IO.println(e);
    }

    public static void viewAllAvailableBooks(){
        for(Book e: books) if(e.isAvailable) IO.println(e);
    }

    public static void findBook(){
        int id = Util.scanInt("enter id: ");
        for(Book e: books){
            if(id == e.id) IO.println(e);
        }
    }

    public static void register(){
        String name = Util.scanStr("enter name: ");
        readers.add(new Reader( name, null));
    }

    public static void borrowBook(){
        int userId = Util.scanInt("enter your id: ");
        while(getReaderById(userId) == null){
            userId = Util.scanInt("wrong id, enter again: ");
        }
        if(getReaderById(userId).borrowedBooks.size() > 2) {
            IO.println("too many books");
            return;
        }
        int bookId = Util.scanInt("enter id of book you want to borrow: ");
        while(getBookById(bookId) == null || !getBookById(bookId).isAvailable){
            bookId = Util.scanInt("wrong id, enter again: ");
        }
        getReaderById(userId).borrowedBooks.add(getBookById(bookId));
        getBookById(bookId).isAvailable = false;
    }

    public static void returnBook(){
        int userId = Util.scanInt("enter your id: ");
        while(getReaderById(userId) == null){
            userId = Util.scanInt("wrong id, enter again: ");
        }
        for(Book e:  getReaderById(userId).borrowedBooks){
            IO.println(e);
        }
        int bookId = Util.scanInt("enter id of book you want to return: ");
        while(getBookById(bookId) == null || !(getReaderById(userId).borrowedBooks.contains(getBookById(bookId)))){
            bookId = Util.scanInt("wrong id, enter again: ");
        }
        getReaderById(userId).borrowedBooks.remove(getBookById(bookId));
        getBookById(bookId).isAvailable = true;
    }

    public static Book getBookById(int id){
        for(Book e: books) if(e.id == id) return e;
        return null;
    }

    public static Reader getReaderById(int id){
        for(Reader e: readers) if(e.id == id) return e;
        return null;
    }

}
