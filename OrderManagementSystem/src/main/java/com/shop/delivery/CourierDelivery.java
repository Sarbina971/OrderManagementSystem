package com.shop.delivery;

import com.shop.Order;

public class CourierDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Delivering order via courier: " + order.getOrderSummary());
    }
}
