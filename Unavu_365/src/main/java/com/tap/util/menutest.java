package com.tap.util;

import java.util.List;

import com.unavu.dao.MenuDAO;          // ✅ MISSING IMPORT (FIXED)
import com.unavu.daoimpl.MenuDAOImpl;
import com.unavu.model.Menu;

public class menutest {

    public static void main(String[] args) {

        MenuDAO dao = new MenuDAOImpl();

        System.out.println("===== TEST 1: GET ALL MENUS =====");
        List<Menu> allMenus = dao.getAllMenus();

        if (allMenus.isEmpty()) {
            System.out.println("❌ No menus found (table empty or query issue)");
        } else {
            System.out.println("✅ Total menus found: " + allMenus.size());
            for (Menu m : allMenus) {
                System.out.println(m);
            }
        }

        System.out.println("\n===== TEST 2: GET MENUS BY RESTAURANT ID =====");

        int restaurant_id = 1; // MUST exist in DB
        List<Menu> restaurantMenus = dao.getMenuByRestaurantId(restaurant_id);

        if (restaurantMenus.isEmpty()) {
            System.out.println("❌ No menus for restaurant_id = " + restaurant_id);
        } else {
            System.out.println("✅ Menus for restaurant_id = " + restaurant_id);
            for (Menu m : restaurantMenus) {
                System.out.println(m);
            }
        }

        System.out.println("\n===== TEST COMPLETED =====");
    }
}
