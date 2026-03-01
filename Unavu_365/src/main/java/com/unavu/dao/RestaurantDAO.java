package com.unavu.dao;

import java.util.List;
import com.unavu.model.Restaurant;

public interface RestaurantDAO {
    int addRestaurant(Restaurant restaurant);
    Restaurant getRestaurantById(int restaurant_id);
    List<Restaurant> getAllRestaurants();
    void updateRestaurant(Restaurant restaurant);
    void deleteRestaurant(int restaurant_id);
}
