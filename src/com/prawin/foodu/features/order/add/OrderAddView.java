package com.prawin.foodu.features.order.add;

import com.prawin.foodu.data.dto.MenuItem;
import com.prawin.foodu.data.dto.Order;
import com.prawin.foodu.data.dto.Restaurant;
import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.menuitem.add.MenuItemAddModel;
import com.prawin.foodu.util.ConsoleInput;
import com.prawin.foodu.util.ParserHelper;

import java.util.Scanner;

public class OrderAddView {
    private final OrderAddModel orderAddModel;
    private final Scanner scanner;

    private final User currentUser;

    public OrderAddView(User currentUser) {
        this.orderAddModel = new OrderAddModel(this);
        this.scanner = ConsoleInput.getScanner();
//        this.currentRestaurant = currentRestaurant;
        this.currentUser = currentUser;
//        this.grandTotal = grandTotal;
    }

    public void init() {
        System.out.println();

        System.out.println("Total Amount: ₹" + orderAddModel.getTotalAmount(currentUser.getId()));
        System.out.println("Select Payment:");
        System.out.println("1. UPI ");
        System.out.println("2. CASH ON DELIVERY ");
        System.out.println("3. CARD ");


        Order.PaymentType paymentType = promptPaymentType();

       orderAddModel.placeOrder(currentUser.getId(), paymentType, currentUser.getAddress());
    }

    Order.PaymentType promptPaymentType() {
        while (true) {
            String input = scanner.nextLine();
            String error = orderAddModel.validatePaymentType(input);
            if(error == null) {
                if (ParserHelper.isCard(input)) {
                    return Order.PaymentType.CARD;
                } else if(ParserHelper.isCard(input)){
                    return Order.PaymentType.CASH;
                } else {
                    return Order.PaymentType.UPI;
                }
            }
            showErrorMessage(error);
        }
    }
    void onOrderAddFailed(String message) {
        System.out.println(message);
    }

    void onOrderAdd(Long orderId) {
        System.out.println();
        System.out.println("placed order successfully.");
        System.out.println("order id: " + orderId);
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }

}
