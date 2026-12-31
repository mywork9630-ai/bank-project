package org.example.shop;

import java.util.TooManyListenersException;

public class CartItem {
    Product product;
    int quantity;

    public int wholePrice(){
        return product.price * quantity;
    }

    public CartItem(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
    }
}
