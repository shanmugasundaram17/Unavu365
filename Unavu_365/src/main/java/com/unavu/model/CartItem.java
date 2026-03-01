package com.unavu.model;

public class CartItem {

    private int item_id;
    private String name;
    private double price;
    private int quantity;

    public CartItem(int item_id, String name, double price, int quantity) {
        this.item_id = item_id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getItem_id() {
        return item_id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
