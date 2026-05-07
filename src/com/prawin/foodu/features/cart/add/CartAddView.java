package com.prawin.foodu.features.cart.add;

import com.prawin.foodu.data.dto.CartItem;
import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.menuitem.add.MenuItemAddModel;
import com.prawin.foodu.util.ConsoleInput;
import com.prawin.foodu.util.ParserHelper;

import java.util.Scanner;

public class CartAddView {
    private final CartAddModel cartAddModel;
    private final Scanner scanner;
    private final Restaurant currentRestaurant;
    private final User currentUser;

    public CartAddView(Restaurant currentRestaurant, User currentUser) {
        this.cartAddModel = new CartAddModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentRestaurant = currentRestaurant;
        this.currentUser = currentUser;
    }



    public void init() {
        System.out.println();
        System.out.println("Add a new menu to the system");


        Long menuItemId = promptMenuItemId();
        Long quantity = promptMenuItemQuantity();


        cartAddModel.addCartItem(currentUser.getId(), currentRestaurant.getId(), menuItemId, quantity);
    }

    Long promptMenuItemId() {
        while (true) {
            System.out.print("Enter menu item id: ");
            Long input = scanner.nextLong();
            scanner.nextLine();
            String error = cartAddModel.validateMenuItemId(input, currentRestaurant.getId());
            if (error == null) return input;
            showErrorMessage(error);
        }
    }

    Long promptMenuItemQuantity() {
        while (true) {
            System.out.print("Enter menu item quantity: ");
            Long input = scanner.nextLong();
            scanner.nextLine();
            String error = cartAddModel.validateMenuItemQuantity(input);
            if (error == null) return input;
            showErrorMessage(error);
        }
    }

    String promptClearCartItem() {
        while (true) {
            System.out.print("Cart has items from another restaurant. (yes/no): ");
            String input = scanner.next();

            String error = cartAddModel.validCartClear(input);
            if(error == null) {
                if (ParserHelper.isYes(input)) {
                    return "yes";
                } else {
                    return "no";
                }
            }
            showErrorMessage(error);
        }
    }

    void onCartItemAddFailed(String message) {
        System.out.println(message);
    }
    void onCartItemAdd(CartItem cartItem, Long  userId, Long restaurantId) {
        System.out.println();
        if(cartAddModel.hasOtherRestaurantItems(userId, restaurantId)==null) {
            System.out.println("Item added successfully.");
            System.out.println("CartItem id: " + cartItem.getId());
        } else {
            String input = promptClearCartItem();
            if (ParserHelper.isYes(input)) {
                cartAddModel.clearCart(userId);
                System.out.println("Item added successfully.");
                System.out.println("CartItem id: " + cartItem.getId());
            } else {
                System.out.println("item not added.");
            }
        }
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }

}
