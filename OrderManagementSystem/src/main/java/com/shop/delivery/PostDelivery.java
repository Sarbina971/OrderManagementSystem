package com.shop.delivery;

import com.shop.Order;

public class PostDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Delivering order via postal service: " + order.getOrderSummary());
    }
}
