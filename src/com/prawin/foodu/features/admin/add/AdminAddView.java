package com.prawin.foodu.features.admin.add;

import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.util.ConsoleInput;


import java.util.Scanner;

public class AdminAddView {

    private final AdminAddModel restaurantAddModel;
    private final Scanner scanner;
    private final User currentAdmin;

    public AdminAddView(User currentAdmin) {
        this.restaurantAddModel = new AdminAddModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentAdmin = currentAdmin;
    }

    public void init() {
        System.out.println();
        System.out.println("Add a new restaurant to the system");


        String restaurantName = promptName();
        String email = promptEmail();
        String password = promptPassword();
        String mobile = promptMobile();
        String address = promptAddress();


        restaurantAddModel.addRestaurant(currentAdmin.getId(), restaurantName, email, password, mobile, address);
    }

    String promptAddress() {
        while (true) {
            System.out.print("Enter your address: ");
            String input = scanner.nextLine();
            String error = restaurantAddModel.validateAddress(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }
    void showErrorMessage(String message) {
        System.out.println(message);
    }


    private String promptName() {
        while (true) {
            System.out.print("Enter name: ");
            String input = scanner.nextLine();
            String error = restaurantAddModel.validateName(input);
            if (error == null) return input.trim();
            System.out.println(error);
        }
    }

    private String promptEmail() {
        while (true) {
            System.out.print("Enter email: ");
            String input = scanner.nextLine();
            String error = restaurantAddModel.validateEmail(input);
            if (error == null) return input.trim();
            System.out.println(error);
        }
    }

    private String promptPassword() {
        while (true) {
            System.out.print("Enter password (minimum 8 characters with letters and numbers): ");
            String input = scanner.nextLine();
            String error = restaurantAddModel.validatePassword(input);
            if (error != null) {
                System.out.println(error);
                continue;
            }
            System.out.print("Confirm password: ");
            String confirm = scanner.nextLine();
            String confirmError = restaurantAddModel.validateConfirmPassword(input, confirm);
            if (confirmError != null) {
                System.out.println(confirmError);
                continue;
            }
            return input;
        }
    }

    private String promptMobile() {
        while (true) {
            System.out.print("Enter 10 digit mobile number: ");
            String input = scanner.nextLine();
            String error = restaurantAddModel.validateMobile(input);
            if (error == null) return input.trim();
            System.out.println(error);
        }
    }




    void onRestaurantAdded(Restaurant restaurant) {
        System.out.println();
        System.out.println("Restaurant added successfully.");
        System.out.println("Restaurant id: " + restaurant.getRestaurantId());
    }

    void onRestaurantAddFailed(String message) {
        System.out.println(message);
    }
}
