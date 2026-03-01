package com.unavu.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.util.DBconnection;
import com.unavu.dao.RestaurantDAO;
import com.unavu.model.Restaurant;

public class RestaurantDAOImpl implements RestaurantDAO {

    private static final String INSERT_SQL =
        "INSERT INTO restaurant (name, admin_id, address, cuisineType, is_available, image_url, eta, rating) VALUES (?,?,?,?,?,?,?,?)";

    private static final String SELECT_BY_ID_SQL =
        "SELECT * FROM restaurant WHERE restaurant_id = ?";

    private static final String SELECT_ALL_SQL =
        "SELECT * FROM restaurant";

    private static final String UPDATE_SQL =
        "UPDATE restaurant SET name = ?, admin_id = ?, address = ?, cuisineType = ?, is_available = ?, image_url = ?, eta = ?, rating = ? WHERE restaurant_id = ?";

    private static final String DELETE_SQL =
        "DELETE FROM restaurant WHERE restaurant_id = ?";

    @Override
    public int addRestaurant(Restaurant r) {
        int result = 0;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, r.getName());
            ps.setInt(2, r.getAdmin_id());
            ps.setString(3, r.getAddress());
            ps.setString(4, r.getCuisineType());
            ps.setBoolean(5, r.getAvailable());
            ps.setString(6, r.getImage_url());
            ps.setString(7, r.getEta());
            ps.setString(8, r.getRating());

            result = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public Restaurant getRestaurantById(int id) {
        Restaurant r = null;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                r = new Restaurant(
                    rs.getInt("restaurant_id"),
                    rs.getString("name"),
                    rs.getInt("admin_id"),
                    rs.getString("address"),
                    rs.getString("cuisineType"),
                    rs.getBoolean("is_available"),
                    rs.getString("image_url"),
                    rs.getString("eta"),
                    rs.getString("rating")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return r;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> list = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Restaurant r = new Restaurant(
                    rs.getInt("restaurant_id"),
                    rs.getString("name"),
                    rs.getInt("admin_id"),
                    rs.getString("address"),
                    rs.getString("cuisineType"),
                    rs.getBoolean("available"),
                    rs.getString("image_url"),
                    rs.getString("eta"),
                    rs.getString("rating")
                );
                list.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateRestaurant(Restaurant r) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, r.getName());
            ps.setInt(2, r.getAdmin_id());
            ps.setString(3, r.getAddress());
            ps.setString(4, r.getCuisineType());
            ps.setBoolean(5, r.getAvailable());
            ps.setString(6, r.getImage_url());
            ps.setString(7, r.getEta());
            ps.setString(8, r.getRating());
            ps.setInt(9, r.getRestaurant_id());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int id) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
