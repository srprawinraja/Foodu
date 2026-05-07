package com.prawin.foodu.features.restaurant.select;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.menuitem.detail.MenuItemDetailView;
import com.prawin.foodu.features.restaurant.RestaurantMenuView;
import com.prawin.foodu.util.ConsoleInput;

import java.util.Scanner;

public class RestaurantSelectView {

    private final RestaurantSelectModel restaurantSelectModel;
    private final Scanner scanner;
    private final User currentCustomer;

    public RestaurantSelectView(User currentCustomer) {
        this.restaurantSelectModel = new RestaurantSelectModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentCustomer = currentCustomer;
    }

    public void init() {
        System.out.println();
        System.out.println("Select Restaurant");


        Long restaurantId = promptRestaurantId();

        restaurantSelectModel.getRestaurant(restaurantId);
    }

    Long promptRestaurantId() {
        while (true) {
            System.out.print("Enter your restaurant ID: ");
            Long input = scanner.nextLong();
            scanner.nextLine();
            String error = restaurantSelectModel.validateRestaurantId(input);
            if (error == null) return input;
            showErrorMessage(error);
        }
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }

    void onRestaurantGet(Restaurant restaurant) {
        new RestaurantMenuView(restaurant, currentCustomer).init();
    }

    void onRestaurantGetFailed(String message) {
        System.out.println(message);
    }
}
