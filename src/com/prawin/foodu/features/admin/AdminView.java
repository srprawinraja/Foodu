package com.prawin.foodu.features.admin;

import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.admin.add.AdminAddView;
import com.prawin.foodu.features.restaurant.detail.RestaurantDetailView;
import com.prawin.foodu.util.ConsoleInput;

public class AdminView {
    private final AdminModel adminModel;
    private final User currentAdmin;

    public AdminView(User currentAdmin) {
        this.adminModel = new AdminModel(this);
        this.currentAdmin = currentAdmin;
    }
    public void init(){
        adminModel.init(currentAdmin);
    }
    void showMenuItemMenu(){
        while(true) {
            System.out.println();
            System.out.println("Admin");
            System.out.println("1. Add Restaurant");
            System.out.println("2. View Restaurants");
            System.out.println("3. Remove Restaurant");
            System.out.println("4. Update Restaurant");
            System.out.println("5. Back");
            String choice = ConsoleInput.getScanner().nextLine();
            switch (choice) {
                case "1":
                    new AdminAddView(currentAdmin).init();
                    break;
                case "2":
                    new RestaurantDetailView(currentAdmin).init();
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
