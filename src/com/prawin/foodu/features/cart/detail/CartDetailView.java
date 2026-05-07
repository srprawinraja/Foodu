package com.prawin.foodu.features.cart.detail;

import com.prawin.foodu.data.dto.CartItem;
import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.menuitem.detail.MenuItemDetailModel;
import com.prawin.foodu.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class CartDetailView {

    private final CartDetailModel cartDetailModel;
    private final Scanner scanner;
    private final User currentCustomer;

    public CartDetailView(User currentCustomer) {
        this.cartDetailModel = new CartDetailModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.currentCustomer = currentCustomer;
    }

    public void init() {
        System.out.println();
        System.out.println("Cart Items");
        Long customerId = currentCustomer.getId();
        List<CartItem> cartItems = cartDetailModel.getCartItems(customerId);
        if (cartItems.isEmpty()) {
            System.out.println("No cart items found");
        } else {
            System.out.printf(
                    "%-3s %-8s %-25s %-10s %-10s %-12s%n",
                    "#", "ID", "Item Name", "Qty", "Price", "Total"
            );

            for (int i = 0; i < cartItems.size(); i++) {
                CartItem c = cartItems.get(i);

                double total = c.getQuantity() * c.getPrice();

                String row = String.format(
                        "%-3d %-8d %-25s %-10d %-10.2f %-12.2f",
                        (i + 1),
                        c.getId(),
                        truncate(safe(c.getItemName()), 25),
                        c.getQuantity(),
                        c.getPrice(),   // now treated as double
                        total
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

