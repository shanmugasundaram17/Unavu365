package com.tap.util;

import java.util.Scanner;

import com.unavu.dao.RestaurantDAO;
import com.unavu.daoimpl.RestaurantDAOImpl;
import com.unavu.model.Restaurant;

public class Launch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

        System.out.print("Enter Restaurant Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Admin ID (int): ");
        int adminId = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Cuisine Type: ");
        String cuisine = sc.nextLine();

        System.out.print("Available? (1=yes, 0=no): ");
        int availableInt = sc.nextInt();
        boolean available = (availableInt == 1);
        sc.nextLine();

        System.out.print("Enter Image URL: ");
        String imageUrl = sc.nextLine();

        System.out.print("Enter ETA (e.g. '30-40 mins'): ");
        String eta = sc.nextLine();

        System.out.print("Enter Rating (e.g. '4.2'): ");
        String rating = sc.nextLine();

        Restaurant rest = new Restaurant(
                name,
                adminId,
                address,
                cuisine,
                available,
                imageUrl,
                eta,
                rating
        );

        int result = restaurantDAO.addRestaurant(rest);

        if (result > 0) {
            System.out.println("✔ Restaurant added successfully.");
        } else {
            System.out.println("✖ Insertion failed.");
        }

        sc.close();
    }
}
