package com.prawin.foodu.features.cart.detail;

import com.prawin.foodu.data.dto.CartItem;
import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.repositary.FooduDB;
import com.prawin.foodu.features.menuitem.detail.MenuItemDetailView;

import java.util.List;

public class CartDetailModel {
    private final CartDetailView cartDetailView;

    CartDetailModel(CartDetailView cartDetailView) {
        this.cartDetailView = cartDetailView;
    }

    List<CartItem> getCartItems(Long userId) {
        return FooduDB.getInstance().getCartItems(userId);
    }
}

