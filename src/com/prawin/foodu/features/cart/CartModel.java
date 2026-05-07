package com.prawin.foodu.features.cart;

import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.admin.AdminView;

class CartModel {
    private final CartView cartView;
    CartModel(CartView cartView) {
        this.cartView = cartView;
    }
    void init(User currentUser) {
        if (currentUser == null) {
            cartView.showUnauthorized();
            return;
        }
        cartView.showMenuItemMenu();
    }
}

