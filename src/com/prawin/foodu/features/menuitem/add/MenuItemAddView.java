package com.prawin.foodu.features.menuitem.add;

import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.util.ConsoleInput;
import com.prawin.foodu.util.ParserHelper;

import java.util.Scanner;

public class MenuItemAddView {
    private final MenuItemAddModel menuItemAddModel;
    private final Scanner scanner;
    private final Restaurant currentRestaurant;

    public MenuItemAddView(Restaurant currentRestaurant) {
        this.menuItemAddModel = new MenuItemAddModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentRestaurant = currentRestaurant;
    }



    public void init() {
        System.out.println();
        System.out.println("Add a new menu to the system");


        String itemName = promptFoodName();
        String description = promptDescription();
        Long price = promptPrice();
        String categoryName = promptCategoryName();
        MenuItem.AvailabilityStatus availabilityStatus = promptAvailabilityOfDish();



        menuItemAddModel.addMenuItem(currentRestaurant.getId(), itemName, description, price, categoryName, availabilityStatus);
    }
    String promptFoodName() {
        while (true) {
            System.out.print("Enter your food name: ");
            String input = scanner.nextLine();
            String error = menuItemAddModel.validateFoodName(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }
    String promptCategoryName() {
        while (true) {
            System.out.print("Enter category name: ");
            String input = scanner.nextLine();
            String error = menuItemAddModel.validateCategoryName(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }
    String promptDescription() {
        while (true) {
            System.out.print("Enter description : ");
            String input = scanner.nextLine();
            String error = menuItemAddModel.validateDescription(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }
    Long promptPrice() {
        while (true) {
            System.out.print("Enter price: ");
            Long input = scanner.nextLong();
            scanner.nextLine();

            String error = menuItemAddModel.validatePrice(input);
            if (error == null) return input;
            showErrorMessage(error);
        }
    }
    MenuItem.AvailabilityStatus promptAvailabilityOfDish() {
        while (true) {
            System.out.print("Is the item available (yes/no): ");
            String input = scanner.next();

            String error = menuItemAddModel.validateAvailability(input);
            if(error == null) {
                if (ParserHelper.isYes(input)) {
                    return MenuItem.AvailabilityStatus.AVAILABLE;
                } else {
                    return MenuItem.AvailabilityStatus.UNAVAILABLE;
                }
            }
            showErrorMessage(error);
        }
    }
    void onMenuItemAddFailed(String message) {
        System.out.println(message);
    }
    void onMenuItemAdd(Long menuItemId) {
        System.out.println();
        System.out.println("MenuItem added successfully.");
        System.out.println("MenuItem id: " + menuItemId);
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }

}
