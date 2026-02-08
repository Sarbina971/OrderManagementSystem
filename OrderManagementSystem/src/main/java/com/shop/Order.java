package com.shop;

import com.shop.payments.IPayment;
import com.shop.delivery.IDelivery;
import com.shop.notifications.INotification;
import com.shop.discounts.Discount;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<String> items = new ArrayList<>();
    private List<Double> prices = new ArrayList<>();
    private IPayment paymentMethod;
    private IDelivery deliveryMethod;
    private List<INotification> notifications = new ArrayList<>();
    private List<Discount> discounts = new ArrayList<>();

    public void addItem(String item, double price) {
        items.add(item);
        prices.add(price);
    }

    public void setPaymentMethod(IPayment paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setDeliveryMethod(IDelivery deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public void addNotification(INotification notification) {
        notifications.add(notification);
    }

    public void addDiscount(Discount discount) {
        discounts.add(discount);
    }

    public double calculateTotal() {
        double total = prices.stream().mapToDouble(Double::doubleValue).sum();
        for (Discount discount : discounts) {
            total = discount.applyDiscount(total);
        }
        return total;
    }

    public void checkout() {
        double total = calculateTotal();
        paymentMethod.processPayment(total);
        deliveryMethod.deliverOrder(this);
        notifyCustomer("Your order has been processed. Total: $" + total);
    }

    private void notifyCustomer(String message) {
        for (INotification notification : notifications) {
            notification.sendNotification(message);
        }
    }

    public String getOrderSummary() {
        return String.join(", ", items);
    }
}
