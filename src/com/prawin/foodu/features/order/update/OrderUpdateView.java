package com.prawin.foodu.features.order.update;

import com.prawin.foodu.data.dto.Order;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class OrderUpdateView {
    private final OrderUpdateModel orderUpdateModel;
    private final Restaurant currentRestaurant;

    public OrderUpdateView(Restaurant currentRestaurant) {
        this.orderUpdateModel = new OrderUpdateModel(this);
        this.currentRestaurant = currentRestaurant;
    }

    public void init() {
        orderUpdateModel.init(currentRestaurant.getId());
    }

    public void showNoOrders() {
        System.out.println("No orders found for your restaurant.");
    }

    public void showOrders(List<Order> orders) {
        System.out.println("\n--- Orders ---");
        for (Order order : orders) {
            System.out.println("ID: " + order.getId() + " | Order ID: " + order.getOrderId() +
                    " | Status: " + order.getOrderStatus() + " | Total: $" + order.getTotalAmount());
        }

        Scanner scanner = ConsoleInput.getScanner();
        System.out.print("\nEnter the ID of the order you want to update (or '-1' to cancel): ");
        String idInput = scanner.nextLine();
        try {
            Long orderId = Long.parseLong(idInput);
            if (orderId == -1) return;

            System.out.println("Select new status:");
            System.out.println("1. ACCEPTED");
            System.out.println("2. PREPARING");
            System.out.println("3. READY");
            System.out.println("4. DELIVERED");
            System.out.println("5. CANCELLED");
            System.out.print("Enter choice: ");
            String statusChoice = scanner.nextLine();

            orderUpdateModel.updateOrderStatus(orderId, statusChoice);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid order ID.");
        }
    }

    public void showError(String message) {
        System.out.println("Error: " + message);
    }

    public void showSuccess(String message) {
        System.out.println("Success: " + message);
    }
}
