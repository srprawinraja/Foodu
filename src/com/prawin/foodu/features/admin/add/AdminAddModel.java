package com.prawin.foodu.features.admin.add;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.data.repositary.FooduDB;

import java.util.Locale;
import java.util.regex.Pattern;

public class AdminAddModel {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[6-9]\\d{9}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[A-Za-z])(?=.*\\d).{8,}$");
    private static final int MIN_NAME_LENGTH = 3;
    private static final int MAX_NAME_LENGTH = 50;
    private static final int MIN_AGE_YEARS = 18;
    private final AdminAddView adminAddView;
    AdminAddModel(AdminAddView adminAddView) {
        this.adminAddView = adminAddView;
    }
    void addRestaurant(Long managedById, String name, String email, String password, String mobile, String address) {
        Restaurant restaurant = new Restaurant();
        User user = new User();
        user.setName(name.trim());
        user.setEmail(email.trim());
        user.setPassword(password);
        user.setPhone(mobile.trim());
        user.setAddress(address.trim());
        user.setRole(User.Role.RESTAURANT);

        User saved = FooduDB.getInstance().addUser(user);

        restaurant.setUserId(user.getId());
        restaurant.setRestaurantName(name.trim());
        restaurant.setRestaurantEmail(email.trim());
        restaurant.setRestaurantPhone(mobile.trim());
        restaurant.setManagedById(managedById);
        restaurant.setRestaurantAddress(address.trim());
        restaurant.setStatus(Restaurant.Status.ACTIVE);


        FooduDB.getInstance().addRestaurant(restaurant);

        if (saved == null) {
            adminAddView.onRestaurantAddFailed("Could not add employee. Please try again.");
            return;
        }
        adminAddView.onRestaurantAdded(restaurant);
    }
    String validateConfirmPassword(String password, String confirmPassword) {
        if (confirmPassword == null || !confirmPassword.equals(password)) {
            return "Passwords do not match";
        }
        return null;
    }
    String validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return "Email cannot be empty";
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            return "Enter a valid email address";
        }
        return null;
    }
    String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Name cannot be empty";
        }
        String trimmed = name.trim();
        if (trimmed.length() < MIN_NAME_LENGTH || trimmed.length() > MAX_NAME_LENGTH) {
            return "Name must be between " + MIN_NAME_LENGTH + " and " + MAX_NAME_LENGTH + " characters";
        }
        return null;
    }
    String validatePassword(String password) {
        if (password == null || password.isEmpty()) {
            return "Password cannot be empty";
        }
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            return "Password must be at least 8 characters and contain letters and numbers";
        }
        return null;
    }
    String validateMobile(String mobile) {
        if (mobile == null || mobile.trim().isEmpty()) {
            return "Mobile number cannot be empty";
        }
        if (!MOBILE_PATTERN.matcher(mobile.trim()).matches()) {
            return "Enter a valid 10 digit mobile number";
        }
        return null;
    }
    String validateAddress(String address) {
        if(address == null || address.trim().isEmpty()) {
            return "Address cannot be empty";
        }
        if(address.length() < MIN_NAME_LENGTH || address.length() > MAX_NAME_LENGTH) {
            return "Address must be between " + MIN_NAME_LENGTH + " and " + MAX_NAME_LENGTH + " characters";
        }
        return null;
    }
}
