package com.prawin.foodu.data.repositary;

import com.prawin.foodu.data.dto.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FooduDB {
    private final List<User> users = new ArrayList<>();
    private final List<Restaurant> restaurants = new ArrayList<>();
    private final List<MenuItem> menuItems = new ArrayList<>();
    private final List<CartItem> cartItems = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private final List<OrderItem> orderItems = new ArrayList<>();

    private long cartItemPK = 0L;
    private long userPk = 0L;
    private long restaurantPk = 0L;
    private long menuItemPk = 0L;
    private long orderPk = 0L;
    private long orderItemPk = 0L;
    private static FooduDB instance;

    private FooduDB() {
        User admin = new User();
        admin.setName("admin");
        admin.setEmail("admin@gmail.com");
        admin.setPassword("admin123");
        admin.setPhone("6789054321");
        admin.setAddress("tenkasi");
        admin.setRole(User.Role.ADMIN);
        addUser(admin);

        User customer = new User();
        customer.setName("customer");
        customer.setEmail("customer@gmail.com");
        customer.setPassword("customer123");
        customer.setPhone("6789054321");
        customer.setAddress("tenkasi");
        customer.setRole(User.Role.CUSTOMER);
        addUser(customer);

        User restaurantCustomer = new User();
        restaurantCustomer.setName("prawin");
        restaurantCustomer.setEmail("prawin@gmail.com");
        restaurantCustomer.setPassword("prawin123");
        restaurantCustomer.setPhone("6789054321");
        restaurantCustomer.setAddress("madurai");
        restaurantCustomer.setRole(User.Role.RESTAURANT);
        addUser(restaurantCustomer);


        Restaurant restaurant = new Restaurant();
        restaurant.setUserId(2L);
        restaurant.setRestaurantName("janaki");
        restaurant.setRestaurantEmail("janaki@gmail.com");
        restaurant.setRestaurantPhone("9876543211");
        restaurant.setManagedById(0L);
        restaurant.setRestaurantAddress("madurai");
        restaurant.setStatus(Restaurant.Status.ACTIVE);


        MenuItem menuItem = new MenuItem();
        menuItem.setItemName("parotta");
        menuItem.setDescription("spicy chalna with parotta");
        menuItem.setPrice(10L);
        menuItem.setCategory("fast food");
        menuItem.setAvailabilityStatus(MenuItem.AvailabilityStatus.AVAILABLE);
        menuItem.setRestaurantId(0L);
        addMenuItem(menuItem);
        addRestaurant(restaurant);
    }
    public static FooduDB getInstance() {
        if (instance == null) {
            instance = new FooduDB();
        }
        return instance;
    }
    public Long getLastPk(){
        return userPk;
    }
    public List<User> getUsers() {
        return users;
    }

    public User addUser(User user) {
        if (user == null) return null;
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) return null;

        user.setId(userPk);
        user.setUserId(String.format(Locale.ROOT, "USR%05d", userPk));
        user.setStatus(User.Status.ACTIVE);
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(System.currentTimeMillis());
        }
        userPk++;

        users.add(user);
        return user;
    }


    public Restaurant addRestaurant(Restaurant restaurant) {
        if (restaurant == null) return null;

        restaurant.setId(restaurantPk);
        restaurant.setRestaurantId(String.format(Locale.ROOT, "RES%05d", restaurantPk));
        if (restaurant.getCreatedAt() == null) {
            restaurant.setCreatedAt(System.currentTimeMillis());
        }

        restaurantPk++;

        restaurants.add(restaurant);
        return restaurant;
    }

    public MenuItem addMenuItem(MenuItem menuItem) {
        if (menuItem == null) return null;

        menuItem.setId(menuItemPk);
        menuItem.setMenuItemId(String.format(Locale.ROOT, "MEN%05d", menuItemPk));
        if (menuItem.getCreatedAt() == null) {
            menuItem.setCreatedAt(System.currentTimeMillis());
        }

        menuItemPk++;

        menuItems.add(menuItem);
        return menuItem;
    }

    public CartItem addCartItem(CartItem cartItem) {
        if (cartItem == null) return null;
        MenuItem menuItem = getMenuItem(cartItem.getItemId(), cartItem.getRestaurantId());
        cartItem.setId(cartItemPK);
        cartItem.setItemName(menuItem.getItemName());
        cartItem.setPrice(menuItem.getPrice());
        cartItem.setCartItemId(String.format(Locale.ROOT, "MEN%05d", restaurantPk));
        if (cartItem.getCreatedAt() == null) {
            cartItem.setCreatedAt(System.currentTimeMillis());
        }

        cartItemPK++;

        cartItems.add(cartItem);
        return cartItem;
    }

    public Order placeOrder(Order order) {
        if (order == null || cartItems.isEmpty()) return null;
        order.setId(orderPk);
        order.setOrderStatus(Order.OrderStatus.PENDING);
        order.setOrderId(String.format(Locale.ROOT, "ORD%05d", restaurantPk));
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(System.currentTimeMillis());
        }

        orders.add(order);
        List<CartItem> cartItems = getCartItems(order.getUserId());
        for(CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setId(orderItemPk);
            orderItem.setPrice(cartItem.getTotalPrice());
            orderItem.setOrderId(order.getId());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setItemId(cartItem.getItemId());
            orderItem.setItemName(cartItem.getItemName());
            orderItems.add(orderItem);
            orderItemPk++;
        }
        clearCart(order.getUserId());
        orderPk++;
        return order;
    }


    public User authenticateUser(String email, String password) {
        User customer = getUserByEmail(email);
        if (customer == null) return null;
        if (password == null || !password.equals(customer.getPassword())) return null;
        return customer;
    }

    public User getUserByEmail(String email) {
        if (email == null) return null;
        String key = email.trim().toLowerCase(Locale.ROOT);
        if (key.isEmpty()) return null;
        for (User current : users) {
            if (current.getEmail() != null
                    && current.getEmail().trim().toLowerCase(Locale.ROOT).equals(key)) {
                return current;
            }
        }
        return null;
    }

    public List<Restaurant> getRestaurants(Long adminId) {
        List<Restaurant> adminsRestaurants = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getManagedById().equals(adminId)) {
                adminsRestaurants.add(restaurant);
            }
        }
        return adminsRestaurants;
    }

    public List<Restaurant> getRestaurants() {
        return restaurants;
    }

    public Restaurant getRestaurant(Long restaurantId) {
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getId().equals(restaurantId)) {
                return restaurant;
            }
        }
        return null;
    }

    public Restaurant findRestaurantOfTheUser(Long userId) {
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getUserId().equals(userId)) {
                return restaurant;
            }
        }
        return null;
    }
    public Double getGrandTotal(Long userId) {
        List<CartItem> cartItems = new ArrayList<>();
        Double grandTotal = 0.0;
        for (CartItem cartItem : cartItems) {
            if (cartItem.getUserId().equals(userId)) {
                grandTotal+=cartItem.getTotalPrice();
            }
        }
        return grandTotal;
    }

    public List<MenuItem> getMenuItems(Long restaurantId) {
        List<MenuItem> restaurantMenuItems = new ArrayList<>();
        for (MenuItem menuItem : menuItems) {
            if (menuItem.getRestaurantId().equals(restaurantId)) {
                restaurantMenuItems.add(menuItem);
            }
        }
        return restaurantMenuItems;
    }
    public List<CartItem> getCartItems(Long customerId) {
        List<CartItem> customerCartItems = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            if (cartItem.getUserId().equals(customerId)) {
                customerCartItems.add(cartItem);
            }
        }
        return customerCartItems;
    }

    public List<Order> getOrders(Long customerId) {
        List<Order> customerOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getUserId().equals(customerId)) {
                customerOrders.add(order);
            }
        }
        return customerOrders;
    }

    public List<Order> getOrdersByRestaurant(Long restaurantId) {
        List<Order> restaurantOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getRestaurantId().equals(restaurantId)) {
                restaurantOrders.add(order);
            }
        }
        return restaurantOrders;
    }

    public Order getOrder(Long orderId) {
        for (Order order : orders) {
            if (order.getId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    public List<OrderItem> getOrderItems(Long customerId) {
        List<OrderItem> customerOrderItems = new ArrayList<>();
        for (OrderItem orderItem : orderItems) {
            if (orderItem.getOrderId().equals(customerId)) {
                customerOrderItems.add(orderItem);
            }
        }
        return customerOrderItems;
    }

    public MenuItem getMenuItem(Long menuItemId, Long restaurantId) {
        for (MenuItem menuItem : menuItems) {
            if (menuItem.getRestaurantId().equals(restaurantId) &&  menuItem.getId().equals(menuItemId)) {
                return menuItem;
            }
        }
        return null;
    }

    public Double getTotalAmountFromCart(Long customerId) {
        List<CartItem> cartItems = getCartItems(customerId);
        Double totalAmount =  0.0;
        for (CartItem cartItem : cartItems) {
            totalAmount += cartItem.getTotalPrice();
        }
        return totalAmount;
    }

    public void clearCart(Long customerId) {
        cartItems.removeIf(cartItem -> cartItem.getUserId().equals(customerId));
    }

    public Long getRestaurantId(){
        return cartItems.getFirst().getRestaurantId();
    }



}

