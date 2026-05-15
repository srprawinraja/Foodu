package com.prawin.foodu.features.home;

import com.prawin.foodu.data.dto.Order;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.cart.CartView;
import com.prawin.foodu.features.menuitem.MenuItemView;
import com.prawin.foodu.features.order.OrderView;
import com.prawin.foodu.features.order.detail.OrderDetailView;
import com.prawin.foodu.features.order.update.OrderUpdateView;
import com.prawin.foodu.features.restaurant.RestaurantBrowseView;
import com.prawin.foodu.util.ConsoleInput;

import java.util.Scanner;

public class HomeView {
    private final HomeModel homeModel;
    private final User currentCustomer;
    private final Restaurant currentRestaurant;

//    public HomeView(Restaurant currentRestaurant) {
//        this.homeModel = new HomeModel(this);
//        currentCustomer = null;
//        this.currentRestaurant = currentRestaurant;
//    }

    public HomeView(User currentCustomer) {
        this.homeModel = new HomeModel(this);
        this.currentCustomer = currentCustomer;
        currentRestaurant = null;
    }
    public void init(){
        homeModel.init(currentCustomer);
    }
    void showCustomerMenu(){
        while(true) {
            System.out.println();
            System.out.println("Customer");
            System.out.println("1. Browse Restaurants");
            System.out.println("2. View Cart");
            System.out.println("3. View Profile");
            System.out.println("4. View My Orders");
            System.out.println("5. Sign out");
            String choice = ConsoleInput.getScanner().nextLine();
            switch (choice) {
                case "1":
                    new RestaurantBrowseView(currentCustomer).init();
                    break;
                case "2":
                    new CartView(currentCustomer).init();
                    break;
                case "3":
                    // new EmployeeAddView(employee).init();
                    break;
                case "4":
                    new OrderDetailView(currentCustomer).init();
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
    void showUnauthorized() {
        System.out.println("Your account role is not set. Contact your administrator.");
    }
}
