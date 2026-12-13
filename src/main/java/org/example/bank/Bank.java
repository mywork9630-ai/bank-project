package org.example.bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bank {

    static Scanner scanner = new Scanner(System.in);
    static List<String> passwords = new ArrayList<>(List.of("12go", "34of"));
    static List<String> logins = new ArrayList<>(List.of("petro", "kapu"));
    static List<Integer> money = new ArrayList<>(List.of(12, 600));
    static String name;

    public static void main(){
        preLogin();
    }

    public static void menu(){
        int option;
        int a = logins.indexOf(name);
        IO.print("hello "+name);
        IO.println(" your balance: "+money.get(a)+" UAH");
        IO.println(" choose an option: 1(sent money) , 2(log out) , 3(add money)");
        option = scanner.nextInt();
        clear();
        if(option == 1) sentMoney();
        if(option == 2) logOut();
        if(option == 3) addMoney();
    }

    public static void addMoney(){
        int aMoney;
        int a = logins.indexOf(name);
        int yMoney = money.get(a);
        while (true){
            IO.println("enter how much money you want to add: ");
            aMoney = scanner.nextInt();
            if(aMoney < 0) IO.println(" sho robish dalbayob! ");
            else break;
        }
        yMoney += aMoney;
        money.set(a, yMoney);
        clear();
        menu();
    }

    public static void sentMoney(){
        String cName;
        int sMoney;
        int yMoney;
        int a = logins.indexOf(name);
        yMoney = money.get(a);
        while (true) {
            IO.print("enter a person login who you want sent money to: ");
            cName = scanner.next();
            if (!logins.contains(cName)){
                IO.println("huynya:(, try again ");
            }
            else break;
        }
        int b = logins.indexOf(cName);
        int hMoney = money.get(b);
        while (true) {
            IO.print("enter how much you want to sent: ");
            sMoney = scanner.nextInt();
            if(sMoney <= yMoney && sMoney > 0) break;
            else IO.println("not enough cash:(, try again ");
        }
        hMoney += sMoney;
        money.set(b, hMoney);
        yMoney -= sMoney;
        money.set(a, yMoney);
        clear();
        menu();
    }

    public static void logOut(){
        name = null;
        clear();
        preLogin();
    }

    public static void clear(){
        for(int i = 0; i < 30; i++){
            IO.println("");
        }
    }

    public static void preLogin(){
        int option;
        IO.println("choose option: 1(logIn) or 2(register)");
        IO.print("enter number: ");
        option = scanner.nextInt();
        clear();
        if(option == 1) logIn();
        if(option == 2) register();
    }

    public static void register(){
        String password;
        IO.print("create an login: ");
        name = scanner.next();
        while (true) {
            if (logins.contains(name)) {
                IO.print("login is already exist, enter another:");
                name = scanner.next();
            }
            else {
                logins.addLast(name);
                break;
            }
        }
        IO.print("create an password: ");
        password = scanner.next();
        passwords.addLast(password);
        money.addLast(0);
        clear();
        menu();
    }

    public static void logIn(){
        String b;
        while (true){
            IO.print("Введіть логін: ");
            name = scanner.next();
            if(logins.contains(name)){
                IO.println("good");
                break;
            }
            else IO.println("bad");
        }
        while (true){
            IO.print("Введіть пароль: ");
            b = scanner.next();
            if(passwords.indexOf(b) == logins.indexOf(name)){
                IO.println("good");
                break;
            }
            else IO.println("bad");
        }
        clear();
        menu();
    }
}