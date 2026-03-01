package com.unavu.dao;

import java.util.List;
import com.unavu.model.Menu;

public interface MenuDAO {
	
	Menu getMenuById(int menuId);


    List<Menu> getAllMenus();

    List<Menu> getMenuByRestaurantId(int restaurant_id);
}
