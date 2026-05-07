package com.prawin.foodu.features.order.update;

import com.prawin.foodu.data.dto.Order;
import com.prawin.foodu.data.repositary.FooduDB;

import java.util.List;

public class OrderUpdateModel {
    private final OrderUpdateView orderUpdateView;

    public OrderUpdateModel(OrderUpdateView orderUpdateView) {
        this.orderUpdateView = orderUpdateView;
    }

    public void init(Long restaurantId) {
        List<Order> orders = FooduDB.getInstance().getOrdersByRestaurant(restaurantId);
        if (orders.isEmpty()) {
            orderUpdateView.showNoOrders();
            return;
        }
        orderUpdateView.showOrders(orders);
    }

    public void updateOrderStatus(Long orderId, String statusChoice) {
        Order order = FooduDB.getInstance().getOrder(orderId);
        if (order == null) {
            orderUpdateView.showError("Order not found.");
            return;
        }

        Order.OrderStatus newStatus = null;
        switch (statusChoice) {
            case "1": newStatus = Order.OrderStatus.ACCEPTED; break;
            case "2": newStatus = Order.OrderStatus.PREPARING; break;
            case "3": newStatus = Order.OrderStatus.READY; break;
            case "4": newStatus = Order.OrderStatus.DELIVERED; break;
            case "5": newStatus = Order.OrderStatus.CANCELLED; break;
            default:
                orderUpdateView.showError("Invalid status choice.");
                return;
        }

        order.setOrderStatus(newStatus);
        orderUpdateView.showSuccess("Order status updated successfully to " + newStatus.name() + ".");
    }
}
