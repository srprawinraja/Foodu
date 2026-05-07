package com.prawin.foodu.features.menuitem;

import com.prawin.foodu.data.dto.Restaurant;

class MenuItemModel {
    private final MenuItemView menuItemView;
    MenuItemModel(MenuItemView menuItemView) {
        this.menuItemView = menuItemView;
    }
    void init(Restaurant currentRestaurant) {
        if (currentRestaurant == null) {
            menuItemView.showUnauthorized();
            return;
        }
        menuItemView.showMenuItemsMenu();
    }
}
