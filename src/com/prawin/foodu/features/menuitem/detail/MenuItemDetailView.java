package com.prawin.foodu.features.menuitem.detail;

import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class MenuItemDetailView {


    private final MenuItemDetailModel menuItemDetailModel;
    private final Scanner scanner;
    private final Restaurant currentRestaurant;

    public MenuItemDetailView(Restaurant currentRestaurant) {
        this.menuItemDetailModel = new MenuItemDetailModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentRestaurant = currentRestaurant;
    }

    public void init() {
        System.out.println();
        System.out.println("Restaurant");
        Long restaurantId = currentRestaurant.getId();
        List<MenuItem> menuItems = menuItemDetailModel.getMenuItems(restaurantId);
        if (menuItems.isEmpty()) {
            System.out.println("No menu found");
        } else {
            System.out.printf(
                    "%-3s %-10s %-28s %-30s %-10s %-20s %-10s%n",
                    "#", "ID", "Name", "Description", "Price", "Category", "Status"
            );

            for (int i = 0; i < menuItems.size(); i++) {
                MenuItem m = menuItems.get(i);

                String row = String.format(
                        "%-3d %-10d %-28s %-30s %-10d %-20s %-10s",
                        (i + 1),
                        m.getId(),
                        truncate(safe(m.getItemName()), 28),
                        truncate(safe(m.getDescription()), 30),
                        m.getPrice(),
                        truncate(safe(m.getCategory()), 20),
                        m.getAvailabilityStatus() == null ? "-" : m.getAvailabilityStatus().name()
                );

                System.out.println(row);
            }
        }
        System.out.print("Press Enter to return: ");
        scanner.nextLine();
    }

    private String safe(String value) {
        return value == null ? "-" : value;
    }

    private String truncate(String value, int max) {
        if (value.length() <= max) return value;
        return value.substring(0, max - 1) + "~";
    }
}
