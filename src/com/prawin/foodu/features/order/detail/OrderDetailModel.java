package com.prawin.foodu.features.order.detail;

import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.dto.Order;
import com.prawin.foodu.data.dto.OrderItem;
import com.prawin.foodu.data.repositary.FooduDB;
import com.prawin.foodu.features.menuitem.detail.MenuItemDetailView;

import java.util.List;

public class OrderDetailModel {
    private final OrderDetailView orderDetailView;

    OrderDetailModel(OrderDetailView orderDetailView) {
        this.orderDetailView = orderDetailView;
    }

    List<Order> getOrders(Long customerId) {
        return FooduDB.getInstance().getOrders(customerId);
    }

    public List<OrderItem> getOrdersItems(Long id) {
        return  FooduDB.getInstance().getOrderItems(id);
    }
}
