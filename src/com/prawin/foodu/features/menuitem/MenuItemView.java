package com.prawin.foodu.features.menuitem;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.features.menuitem.add.MenuItemAddView;
import com.prawin.foodu.features.menuitem.detail.MenuItemDetailView;
import com.prawin.foodu.util.ConsoleInput;

public class MenuItemView {

    private final MenuItemModel menuItemModel;
    private final Restaurant currentRestaurant;

    public MenuItemView(Restaurant currentRestaurant) {
        this.menuItemModel = new MenuItemModel(this);
        this.currentRestaurant = currentRestaurant;
    }

    public void init() {
        menuItemModel.init(currentRestaurant);
    }

    void showMenuItemsMenu() {
        while (true) {
            System.out.println();
            System.out.println("MenuItem");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View Menu Items");
            System.out.println("3. Update Menu Item");
            System.out.println("4. Remove Menu Item");
            System.out.println("5. Back");
            String choice = ConsoleInput.getScanner().nextLine();
            switch (choice) {
                case "1":
                    new MenuItemAddView(currentRestaurant).init();
                    break;
                case "2":
                    new MenuItemDetailView(currentRestaurant).init();
                    break;
                case "3":
                    // new EmployeeAddView(employee).init();
                    break;
                case "4":
                    // new TaskCreateView(employee).init();
                    break;
                case "5":
                    //new TaskAssignView(employee, AssignMode.MANAGER_ASSIGN).init();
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

