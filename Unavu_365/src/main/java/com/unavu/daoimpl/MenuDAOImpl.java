package com.unavu.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.util.DBconnection;
import com.unavu.dao.MenuDAO;
import com.unavu.model.Menu;

public class MenuDAOImpl implements MenuDAO {

    private static final String SELECT_ALL =
            "SELECT * FROM menu";

    private static final String SELECT_BY_RESTAURANT =
            "SELECT * FROM menu WHERE restaurant_id = ?";
    
    private static final String SELECT_BY_ID =
            "SELECT * FROM menu WHERE menu_id = ?";
    
    @Override
    public Menu getMenuById(int menuId) {

        Menu menu = null;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, menuId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                menu = mapRow(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menu;
    }



    @Override
    public List<Menu> getAllMenus() {

        List<Menu> menuList = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Menu menu = mapRow(rs);
                menuList.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menuList;
    }

    @Override
    public List<Menu> getMenuByRestaurantId(int restaurant_id) {

        List<Menu> menuList = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_RESTAURANT)) {

            ps.setInt(1, restaurant_id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Menu menu = mapRow(rs);
                menuList.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menuList;
    }

    // ✅ single mapping method
    private Menu mapRow(ResultSet rs) throws Exception {
        Menu menu = new Menu();
        menu.setMenu_id(rs.getInt("menu_id"));
        menu.setRestaurant_id(rs.getInt("restaurant_id"));
        menu.setName(rs.getString("name"));
        menu.setDescription(rs.getString("description"));
        menu.setPrice(rs.getDouble("price"));
        menu.setRating(rs.getDouble("rating"));
        menu.setImageUrl(rs.getString("image_url"));
        menu.setType(rs.getString("type"));
        menu.setAvailable(rs.getBoolean("available"));
        return menu;
    }
}
