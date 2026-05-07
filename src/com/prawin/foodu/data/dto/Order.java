package com.prawin.foodu.data.dto;

public class Order {
    private Long id;
    private String orderId;
    private Long userId;          // FK - Users
    private Long restaurantId;    // FK - Restaurants
    private String restaurantName;
    private Double totalAmount;
    private OrderStatus orderStatus;
    private Long createdAt;
    private String deliveryAddress;

    private PaymentType paymentType;
    // Enum for order status
    public enum OrderStatus {
        PENDING,      // user placed order
        ACCEPTED,     // restaurant accepted
        PREPARING,    // cooking
        READY,        // food ready for pickup
        DELIVERED,    // user confirms received
        CANCELLED     // optional
    }

    public enum PaymentType {
        CASH,
        CARD,
        UPI
    }

    // Constructors
    public Order() {
    }



    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }
    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }
}