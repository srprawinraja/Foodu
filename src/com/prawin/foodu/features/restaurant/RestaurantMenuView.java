package com.prawin.foodu.features.restaurant;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.cart.add.CartAddView;
import com.prawin.foodu.features.menuitem.detail.MenuItemDetailView;
import com.prawin.foodu.features.restaurant.detail.RestaurantDetailView;
import com.prawin.foodu.features.restaurant.select.RestaurantSelectView;
import com.prawin.foodu.util.ConsoleInput;

public class RestaurantMenuView {
    private final RestaurantMenuModel restaurantMenuModel;
    private final Restaurant currentRestaurant;
    private final User currentCustomer;
    public RestaurantMenuView(Restaurant currentRestaurant, User currentCustomer) {
        this.restaurantMenuModel = new RestaurantMenuModel(this);
        this.currentRestaurant = currentRestaurant;
        this.currentCustomer = currentCustomer;
    }
    public void init(){
        restaurantMenuModel.init(currentRestaurant);
    }
    void showUnauthorized() {
        System.out.println("Your account role is not set. Contact your administrator.");
    }

    public void showRestaurantMenu() {
        while(true) {
            System.out.println();
            System.out.println("Restaurant Menu:");
            System.out.println("Restaurant: "+currentRestaurant.getRestaurantName());
            System.out.println("1. View Items");
            System.out.println("2. Search Item");
            System.out.println("3. Add Item to Cart");
            System.out.println("4. Back");

            String choice = ConsoleInput.getScanner().nextLine();
            switch (choice) {
                case "1":
                    new MenuItemDetailView(currentRestaurant).init();
                    break;
                case "2":
//                    new AdminDetailView(currentAdmin).init();
                    break;
                case "3":
                    new CartAddView(currentRestaurant, currentCustomer).init();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}

