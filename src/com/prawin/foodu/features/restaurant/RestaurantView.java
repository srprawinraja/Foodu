package com.prawin.foodu.features.restaurant;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.features.menuitem.MenuItemView;
import com.prawin.foodu.features.order.update.OrderUpdateView;
import com.prawin.foodu.util.ConsoleInput;

public class RestaurantView {
    private final RestaurantModel restaurantModel;
    private final Restaurant currentRestaurant;
    public RestaurantView(Restaurant currentRestaurant) {
        this.restaurantModel = new RestaurantModel(this);
        this.currentRestaurant = currentRestaurant;
    }
    public void init(){
        restaurantModel.init(currentRestaurant);
    }
    void showUnauthorized() {
        System.out.println("Your account role is not set. Contact your administrator.");
    }

    public void showRestaurantMenu() {
        while(true) {
            System.out.println();
            System.out.println("Restaurant");
            System.out.println("1. View Profile");
            System.out.println("2. Update Profile");
            System.out.println("3. Manage Menu");
            System.out.println("4. Manage Orders");
            System.out.println("5. Sign out");
            String choice = ConsoleInput.getScanner().nextLine();
            switch (choice) {
                case "1":
                    //new AdminAddView(currentAdmin).init();
                    break;
                case "2":
//                    new AdminDetailView(currentAdmin).init();
                    break;
                case "3":
                    new MenuItemView(currentRestaurant).init();
                    break;
                case "4":
                    new OrderUpdateView(currentRestaurant).init();
                    break;
                case "5":
                    //new TaskAssignView(employee, AssignMode.MANAGER_ASSIGN).init();
                    System.out.println("You have been signed out.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
