package com.prawin.foodu.data.dto;

public class MenuItem {

    private Long id;
    private String menuItemId;
    private Long restaurantId; // Foreign Key reference
    private String itemName;
    private String description;
    private Long price;
    private String category;
    private AvailabilityStatus availabilityStatus;
    private Long createdAt;

    // Enum for item availability
    public enum AvailabilityStatus {
        AVAILABLE,
        UNAVAILABLE
    }

    // Constructors
    public MenuItem() {
    }




    // Getters and Setters

    public void setMenuItemId(String menuItemId) {
        this.menuItemId = menuItemId;
    }
    public String getMenuItemId() {
        return menuItemId;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public AvailabilityStatus getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }
}
