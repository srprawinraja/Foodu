package com.prawin.foodu.features.restaurant;

import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.restaurant.detail.RestaurantDetailView;
import com.prawin.foodu.features.restaurant.select.RestaurantSelectView;
import com.prawin.foodu.util.ConsoleInput;

public class RestaurantBrowseView {
    private final RestaurantBrowseModel restaurantBrowseModel;
    private final User currentCustomer;
    public RestaurantBrowseView(User currentCustomer) {
        this.restaurantBrowseModel = new RestaurantBrowseModel(this);
        this.currentCustomer = currentCustomer;
    }
    public void init(){
        restaurantBrowseModel.init(currentCustomer);
    }
    void showUnauthorized() {
        System.out.println("Your account role is not set. Contact your administrator.");
    }

    public void showRestaurantMenu() {
        while(true) {
            System.out.println();
            System.out.println("Restaurant Select Menu:");
            System.out.println("1. View All Restaurants");
            System.out.println("2. Search Restaurant");
            System.out.println("3. Select Restaurant");
            System.out.println("4. Back");
            String choice = ConsoleInput.getScanner().nextLine();
            switch (choice) {
                case "1":
                    new RestaurantDetailView().init();
                    break;
                case "2":
//                    new AdminDetailView(currentAdmin).init();
                    break;
                case "3":
                    new RestaurantSelectView(currentCustomer).init();
                    break;
                case "4":
                    // new TaskCreateView(employee).init();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
