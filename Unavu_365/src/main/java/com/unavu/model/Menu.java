package com.unavu.model;

public class Menu {

    private int menu_id;
    private int restaurant_id;
    private String name;
    private String description;
    private double price;
    private double rating;
    private String imageUrl;
    private String type;
    private boolean available;

    public Menu() {
    }

    public Menu(int menu_id, int restaurant_id, String name, String description,
                double price, double rating, String imageUrl,
                String type, boolean available) {

        this.menu_id = menu_id;
        this.restaurant_id = restaurant_id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.type = type;
        this.available = available;
    }

    public int getMenu_id() {
        return menu_id;
    }

    public void setMenu_id(int menu_id) {
        this.menu_id = menu_id;
    }

    public int getRestaurant_id() {
        return restaurant_id;
    }

    public void setRestaurant_id(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Menu [menu_id=" + menu_id +
                ", restaurant_id=" + restaurant_id +
                ", name=" + name +
                ", price=" + price +
                ", rating=" + rating +
                ", type=" + type +
                ", available=" + available + "]";
    }
}
