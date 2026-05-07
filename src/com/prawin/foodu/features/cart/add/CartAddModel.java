package com.prawin.foodu.features.cart.add;

import com.prawin.foodu.data.dto.CartItem;
import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.repositary.FooduDB;
import com.prawin.foodu.features.menuitem.add.MenuItemAddView;

import java.util.List;

public class CartAddModel {
    private final CartAddView cartAddView;
    CartAddModel(CartAddView cartAddView) {
        this.cartAddView = cartAddView;
    }

    void addCartItem(Long userId, Long restaurantId, Long itemId, Long quantity){
        CartItem cartItem = new CartItem();
        cartItem.setUserId(userId);
        cartItem.setRestaurantId(restaurantId);
        cartItem.setItemId(itemId);
        cartItem.setQuantity(quantity);

        cartItem = FooduDB.getInstance().addCartItem(cartItem);
        if (cartItem == null) {
            cartAddView.onCartItemAddFailed("Could not add into cart. Please try again.");
            return;
        }
        cartAddView.onCartItemAdd(cartItem, userId, restaurantId);
    }


    String validateMenuItemId(Long menuItemId, Long restaurantId) {
        if (menuItemId == null) {
            return "FoodId cannot be empty";
        }
        if(menuItemId < 0){
            return "FoodId cannot be negative";
        }
        MenuItem menuItem = FooduDB.getInstance().getMenuItem(menuItemId, restaurantId);
        if(menuItem == null){
            return "Item not Found";
        }
        return null;
    }

    String hasOtherRestaurantItems(Long userId, Long restaurantId) {
        if (userId == null || restaurantId == null) {
            return "id cannot be empty";
        }
        if(userId < 0 || restaurantId < 0 ){
            return "id cannot be negative";
        }
        List<CartItem> cartItems = FooduDB.getInstance().getCartItems(userId);
        for(CartItem cartItem : cartItems){
            if(cartItem.getUserId().equals(userId) && !cartItem.getRestaurantId().equals(restaurantId)){
                return "";
            }
        }
        return null;
    }

    String validCartClear(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "cannot be empty";
        }

        if (!input.equalsIgnoreCase("yes") && !input.equalsIgnoreCase("no")) {
            return "Enter only 'yes' or 'no'";
        }

        return null;
    }

    String validateMenuItemQuantity(Long menuItemQuantity) {
        if (menuItemQuantity == null) {
            return "Quantity cannot be empty";
        }
        if(menuItemQuantity < 0){
            return "FoodId cannot be negative";
        }

        return null;
    }


    void clearCart(Long userId) {
        FooduDB.getInstance().clearCart(userId);
    }
}
