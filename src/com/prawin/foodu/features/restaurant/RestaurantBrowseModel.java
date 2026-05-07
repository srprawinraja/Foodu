package com.prawin.foodu.features.restaurant;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;

public class RestaurantBrowseModel {
    private final RestaurantBrowseView restaurantBrowseView;
    RestaurantBrowseModel(RestaurantBrowseView restaurantBrowseView) {
        this.restaurantBrowseView = restaurantBrowseView;
    }
    void init(User currentCustomer) {
        if (currentCustomer == null) {
            restaurantBrowseView.showUnauthorized();
            return;
        }
        restaurantBrowseView.showRestaurantMenu();
    }
}
