package com.prawin.foodu.features.restaurant;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;

public class RestaurantMenuModel {
    private final RestaurantMenuView restaurantMenuView;
    RestaurantMenuModel(RestaurantMenuView restaurantMenuView) {
        this.restaurantMenuView = restaurantMenuView;
    }
    void init(Restaurant currentRestaurant) {
        if (currentRestaurant == null) {
            restaurantMenuView.showUnauthorized();
            return;
        }
        restaurantMenuView.showRestaurantMenu();
    }
}
