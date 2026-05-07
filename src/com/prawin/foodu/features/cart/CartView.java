package com.prawin.foodu.features.cart;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.admin.add.AdminAddView;
import com.prawin.foodu.features.cart.detail.CartDetailView;
import com.prawin.foodu.features.order.add.OrderAddView;
import com.prawin.foodu.features.restaurant.detail.RestaurantDetailView;
import com.prawin.foodu.util.ConsoleInput;

public class CartView {
    private final CartModel cartModel;
    private final User currentUser;
    public CartView(User currentUser) {
        this.cartModel = new CartModel(this);
        this.currentUser = currentUser;
    }
    public void init(){
        cartModel.init(currentUser);
    }
    void showMenuItemMenu(){
        while(true) {
            System.out.println();
            System.out.println("Cart");
            System.out.println("1. View Items");
            System.out.println("2. Remove Item");
            System.out.println("3. Place Order");
            System.out.println("4. Back");
            String choice = ConsoleInput.getScanner().nextLine();
            switch (choice) {
                case "1":
                    new CartDetailView(currentUser).init();
                    break;
                case "2":
                    // new RestaurantDetailView(currentUser).init();
                    break;
                case "3":
                    new OrderAddView(currentUser).init();
                    break;
                case "4":
                    // new TaskCreateView(employee).init();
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
