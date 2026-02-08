package com.shop;

import com.shop.payments.CreditCardPayment;
import com.shop.delivery.CourierDelivery;
import com.shop.notifications.EmailNotification;
import com.shop.notifications.SmsNotification;
import com.shop.discounts.PercentageDiscount;
import com.shop.discounts.FixedAmountDiscount;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        // Добавляем товары
        order.addItem("Laptop", 1000);
        order.addItem("Mouse", 50);

        // Выбираем способ оплаты
        order.setPaymentMethod(new CreditCardPayment());

        // Выбираем способ доставки
        order.setDeliveryMethod(new CourierDelivery());

        // Добавляем уведомления
        order.addNotification(new EmailNotification());
        order.addNotification(new SmsNotification());

        // Добавляем скидки
        order.addDiscount(new PercentageDiscount(10));
        order.addDiscount(new FixedAmountDiscount(20));

        // Оформляем заказ
        order.checkout();
    }
}
