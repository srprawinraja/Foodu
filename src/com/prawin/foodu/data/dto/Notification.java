package com.prawin.foodu.data.dto;

public class Notification {

    private Long notificationId;
    private Long userId;          // FK - Users
    private Long restaurantId;    // FK - Restaurants
    private String message;
    private NotificationStatus notificationStatus;
    private Long createdAt;

    // Enum for notification status
    public enum NotificationStatus {
        READ,
        UNREAD
    }

    // Constructors
    public Notification() {
    }

    public Notification(Long notificationId, Long userId, Long restaurantId,
                        String message, NotificationStatus notificationStatus,
                        Long createdAt) {
        this.notificationId = notificationId;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.message = message;
        this.notificationStatus = notificationStatus;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationStatus getNotificationStatus() {
        return notificationStatus;
    }

    public void setNotificationStatus(NotificationStatus notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }
}