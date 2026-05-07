package com.prawin.foodu.features.order.add;

import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.dto.Order;
import com.prawin.foodu.data.repositary.FooduDB;
import com.prawin.foodu.features.menuitem.add.MenuItemAddView;

public class OrderAddModel {
    private final OrderAddView orderAddView;
    OrderAddModel(OrderAddView orderAddView) {
        this.orderAddView = orderAddView;
    }

    void placeOrder(Long userId, Order.PaymentType paymentType, String deliveryAddress) {
        Order order = new Order();
        order.setUserId(userId);
        order.setPaymentType(paymentType);
        order.setRestaurantName(FooduDB.getInstance().getRestaurant(FooduDB.getInstance().getRestaurantId()).getRestaurantName());
        order.setRestaurantId(FooduDB.getInstance().getRestaurantId());
        order.setTotalAmount(FooduDB.getInstance().getTotalAmountFromCart(userId));
        order.setDeliveryAddress(deliveryAddress);
        Order saved = FooduDB.getInstance().placeOrder(order);

        if (saved == null) {
            orderAddView.onOrderAddFailed("No items found in cart to place the order");
            return;
        }
        orderAddView.onOrderAdd(order.getId());
    }
    String validatePaymentType(String choice) {
        if (choice == null || choice.trim().isEmpty()) {
            return "Payment type cannot be empty";
        }

        try {
            int value = Integer.parseInt(choice);

            if (!(value >= 1 && value <= 3)) {
                return "Payment type must be between 1 and 3";
            }

        } catch (NumberFormatException e) {
            return "Invalid input. Please enter a number between 1 and 3";
        }

        return null;
    }

    public Double getTotalAmount(Long customerId) {
        return FooduDB.getInstance().getTotalAmountFromCart(customerId);
    }
}
