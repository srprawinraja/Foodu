package com.prawin.foodu.features.restaurant.select;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.data.repositary.FooduDB;
import com.prawin.foodu.features.admin.add.AdminAddView;

import java.util.List;
import java.util.regex.Pattern;

public class RestaurantSelectModel {

    private final RestaurantSelectView restaurantSelectView;
    RestaurantSelectModel(RestaurantSelectView restaurantSelectView) {
        this.restaurantSelectView = restaurantSelectView;
    }
    boolean isRestaurantPresent(Long restaurantId) {
        List<Restaurant> restaurantList = FooduDB.getInstance().getRestaurants();
        for (Restaurant restaurant : restaurantList) {
            if (restaurant.getId().equals(restaurantId)) {
                return true;
            }
        }
        return false;
    }
    String validateRestaurantId(Long restaurantId) {
        if (restaurantId == null) {
            return "restaurant id is required";
        }
        if(restaurantId<0){
            return "restaurant id  cannot be negative";
        }
        if(!isRestaurantPresent(restaurantId)){
            return "restaurant not found";
        }
        return null;
    }


    void getRestaurant(Long restaurantId) {
        Restaurant restaurant =  FooduDB.getInstance().getRestaurant(restaurantId);
        restaurantSelectView.onRestaurantGet(restaurant);
    }


}
