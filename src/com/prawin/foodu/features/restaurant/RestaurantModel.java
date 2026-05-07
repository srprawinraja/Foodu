package com.prawin.foodu.features.restaurant;

import com.prawin.foodu.data.dto.Restaurant;

class RestaurantModel {
    private final RestaurantView restaurantView;
    RestaurantModel(RestaurantView restaurantView) {
        this.restaurantView = restaurantView;
    }
    void init(Restaurant restaurant) {
        if (restaurant == null) {
            restaurantView.showUnauthorized();
            return;
        }
        restaurantView.showRestaurantMenu();
    }
}
