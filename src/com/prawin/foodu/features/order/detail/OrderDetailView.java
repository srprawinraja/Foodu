package com.prawin.foodu.features.order.detail;

import com.prawin.foodu.data.dto.*;
import com.prawin.foodu.features.menuitem.detail.MenuItemDetailModel;
import com.prawin.foodu.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class OrderDetailView {


    private final OrderDetailModel orderDetailModel;
    private final Scanner scanner;
    private final User currentCustomer;

    public OrderDetailView(User currentCustomer) {
        this.orderDetailModel = new OrderDetailModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentCustomer = currentCustomer;
    }

    public void init() {
        System.out.println();
        System.out.println("Orders");
        Long customerId = currentCustomer.getId();
        List<Order> orders = orderDetailModel.getOrders(customerId);
        if (orders.isEmpty()) {
            System.out.println("No orders found");
        } else {
            for (int i = 0; i < orders.size(); i++) {
                Order o = orders.get(i);

                System.out.println("Order #" + (i + 1));
                System.out.println("Order ID     : " + o.getId());
                System.out.println("Restaurant   : " + safe(o.getRestaurantName()));
                System.out.println("Address      : " + safe(o.getDeliveryAddress()));
                System.out.println("Payment      : " + o.getPaymentType());
                System.out.println("Status       : " + o.getOrderStatus());
                System.out.printf("Total Amount : ₹%.2f%n", o.getTotalAmount());

                List<OrderItem> items = orderDetailModel.getOrdersItems(o.getId());

                // Items header INSIDE each order
                System.out.println("\nItems:");
                System.out.printf("%-3s %-25s %-10s %-10s%n", "#", "Item", "Qty", "Price");

                double orderTotal = 0;

                for (int j = 0; j < items.size(); j++) {
                    OrderItem item = items.get(j);

                    double itemTotal = item.getPrice() * item.getQuantity();
                    orderTotal += itemTotal;

                    System.out.printf(
                            "%-3d %-25s %-10d ₹%-10.2f%n",
                            (j + 1),  // ✅ fixed index
                            truncate(safe(item.getItemName()), 25),
                            item.getQuantity(),
                            itemTotal
                    );
                }

                System.out.printf("Items Total  : ₹%.2f%n", orderTotal);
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

