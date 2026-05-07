package com.prawin.foodu.features.menuitem.detail;

import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.repositary.FooduDB;

import java.util.List;

public class MenuItemDetailModel {
    private final MenuItemDetailView menuItemDetailView;

    MenuItemDetailModel(MenuItemDetailView menuItemDetailView) {
        this.menuItemDetailView = menuItemDetailView;
    }

    List<MenuItem> getMenuItems(Long restaurantId) {
        return FooduDB.getInstance().getMenuItems(restaurantId);
    }
}

