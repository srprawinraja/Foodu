package com.prawin.foodu.features.menuitem.add;

import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.repositary.FooduDB;

public class MenuItemAddModel {
    private final MenuItemAddView menuItemAddView;
    MenuItemAddModel(MenuItemAddView menuItemAddView) {
        this.menuItemAddView = menuItemAddView;
    }

    void addMenuItem(Long restaurantId, String itemName, String description, Long price, String categoryName, MenuItem.AvailabilityStatus availabilityStatus) {
        MenuItem menuItem = new MenuItem();
        menuItem.setItemName(itemName.trim());
        menuItem.setDescription(description);
        menuItem.setPrice(price);
        menuItem.setCategory(categoryName);
        menuItem.setAvailabilityStatus(availabilityStatus);
        menuItem.setRestaurantId(restaurantId);
        MenuItem saved = FooduDB.getInstance().addMenuItem(menuItem);

        if (saved == null) {
            menuItemAddView.onMenuItemAddFailed("Could not add menu item. Please try again.");
            return;
        }
        menuItemAddView.onMenuItemAdd(menuItem.getId());
    }
    String validatePrice(Long price) {
        if (price == null) {
            return "Price name cannot be empty";
        }
        if(price < 0){
            return  "Price cannot be negative or zero";
        }
        return null;
    }
    String validateAvailability(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Availability cannot be empty";
        }

        if (!input.equalsIgnoreCase("yes") && !input.equalsIgnoreCase("no")) {
            return "Enter only 'yes' or 'no'";
        }

        return null;
    }
    String validateFoodName(String foodName) {
        if (foodName == null || foodName.trim().isEmpty()) {
            return "FoodName cannot be empty";
        }
        return null;
    }
    String validateCategoryName(String foodName) {
        if (foodName == null || foodName.trim().isEmpty()) {
            return "Category name cannot be empty";
        }
        return null;
    }
    String validateDescription(String foodName) {
        if (foodName == null || foodName.trim().isEmpty()) {
            return "Food description name cannot be empty";
        }
        return null;
    }


}
