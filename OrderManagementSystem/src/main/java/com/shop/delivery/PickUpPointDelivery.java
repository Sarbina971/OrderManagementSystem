package com.shop.delivery;

import com.shop.Order;

public class PickUpPointDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Order ready for pickup at pick-up point: " + order.getOrderSummary());
    }
}
