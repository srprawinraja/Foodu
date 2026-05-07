package com.prawin.foodu.features.restaurant.detail;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class RestaurantDetailView {

    private final RestaurantDetailModel restaurantDetailModel;
    private final Scanner scanner;
    private final User currentUser;

    public RestaurantDetailView() {
        this.restaurantDetailModel = new RestaurantDetailModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentUser = null;
    }


    public RestaurantDetailView(User currentUser) {
        this.restaurantDetailModel = new RestaurantDetailModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentUser = currentUser;
    }

    public void init() {
        System.out.println();
        System.out.println("Restaurant");

        List<Restaurant> restaurants = restaurantDetailModel.getRestaurants();
        if(currentUser != null) {
            restaurants = restaurantDetailModel.getRestaurants(currentUser.getId());
        }
        if (restaurants.isEmpty()) {
            System.out.println("You have no restaurant.");
        } else {
            System.out.printf(
                    "%-3s %-8s %-25s %-30s %-18s %-30s %-10s%n",
                    "#", "ID", "Name", "Email", "Phone", "Address", "Status"
            );

            for (int i = 0; i < restaurants.size(); i++) {
                Restaurant r = restaurants.get(i);

                String row = String.format(
                        "%-3d %-8d %-25s %-30s %-18s %-30s %-10s",
                        (i + 1),
                        r.getId(),
                        truncate(safe(r.getRestaurantName()), 25),
                        truncate(safe(r.getRestaurantEmail()), 30),
                        truncate(safe(r.getRestaurantPhone()), 18),
                        truncate(safe(r.getRestaurantAddress()), 30),
                        r.getStatus() == null ? "-" : r.getStatus().name()
                );

                System.out.println(row);
            }
        }
        System.out.print("Press Enter to return: ");
        scanner.nextLine();
    }

    private String safe(String value) {
        return value == null ? "-" : value;
    }

    private String truncate(String value, int max) {
        if (value.length() <= max) return value;
        return value.substring(0, max - 1) + "~";
    }
}
