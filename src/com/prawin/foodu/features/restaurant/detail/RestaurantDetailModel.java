package com.prawin.foodu.features.restaurant.detail;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.repositary.FooduDB;

import java.util.List;

public class RestaurantDetailModel {
    private final RestaurantDetailView restaurantDetailView;

    RestaurantDetailModel(RestaurantDetailView restaurantDetailView) {
        this.restaurantDetailView = restaurantDetailView;
    }

    List<Restaurant> getRestaurants() {
        return FooduDB.getInstance().getRestaurants();
    }
    List<Restaurant> getRestaurants(Long managerId) {
        return FooduDB.getInstance().getRestaurants(managerId);
    }
}


