package org.example.shop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Shop {
    static Scanner scanner = new Scanner(System.in);
    static List<Product> products = new ArrayList<>(List.of(
            new Product(0, "laptop", 25000, 5),
            new Product(1, "mouse", 500, 10),
            new Product(2, "keyboard", 1200, 7)
    ));
    static List<CartItem> bag = new ArrayList<>();
    static int balance;

    static void main() {
        menu();
    }

    static void menu() {
        int a;
        IO.println("========== JAVA SHOP ==========");
        IO.println("1. Переглянути товари");
        IO.println("2. Додати товар у кошик");
        IO.println("3. Переглянути кошик");
        IO.println("4. Видалити товар із кошика");
        IO.println("5. Поповнити баланс");
        IO.println("6. Оформити замовлення");
        IO.println("7. Вийти");
        IO.println("==============================");
        IO.print("Ваш вибір:");
        a = scanner.nextInt();
        if(a == 1) viewProducts();
        if(a == 2) addToBag();
        if(a == 3) viewBag();
        if(a == 4) deleteItemFromBag();
        if(a == 5) addMoneyToBalance();
        if(a == 6) placeOrder();
        if(a == 7) return;
        menu();
    }

    static void viewProducts() {
        for(Product e: products){
            IO.println("ID: "+e.id+" | Name: "+e.name+" | Price: "+e.price+" | Quantity: "+e.quantity);
        }
    }

    static void placeOrder(){
        int summ = 0;
        if(bag.size() == 0){
            IO.print("nothing it the bag");
            return;
        }
        for(CartItem e: bag){
            summ += e.wholePrice();
        }
        if(balance >= summ){
            balance -= summ;
            summ = 0;
        }
        else{
            IO.println("not enough money");
            return;
        }
        for(CartItem e: bag){
            e.product.quantity -= e.quantity;
        }
        bag = new ArrayList<>();
        IO.println("successful buy");
    }

    static  void addMoneyToBalance(){
        int add;
        while(true){
            IO.println("enter how much you want to add: ");
            add = scanner.nextInt();
            if(add >= 0) break;
            else IO.println("huynua try again ");
        }
        balance += add;
    }

    static void deleteItemFromBag(){
        int id;
        IO.print("enter id element you want to delete: ");
        id = scanner.nextInt();
        if( getCartByProductId(id) != null)bag.remove(getCartByProductId(id));
        else IO.println("nothing found");
    }

    static void viewBag() {
        for(CartItem e: bag){
            IO.println(e.product.name+" * "+e.quantity+" = "+e.quantity*e.product.price);
        }
    }

    static void addToBag() {
        int id;
        int num;
        CartItem add;
        IO.println("enter id of product: ");
        id = scanner.nextInt();
        while(getProductById(id) == null) {
            IO.println("wrong id, enter again: ");
            id = scanner.nextInt();
        }
        IO.println("enter how many: ");
        num = scanner.nextInt();
        while(num < 0 || num > getProductById(id).quantity) {
            IO.println("wrong quantity, enter again: ");
            num = scanner.nextInt();
        }
        if(getCartByProductId(id) != null){
            getCartByProductId(id).quantity += num;
        }
        else{
            add = new CartItem(getProductById(id), num);
            bag.add(add);
        }
    }

    static CartItem getCartByProductId(int id) {
        for(CartItem e: bag){
            if(e.product.id == id) return e;
        }
        return null;
    }

    static Product getProductById(int id){
        for(Product e: products){
            if(id == e.id) return e;
        }
        return null;
    }
}
