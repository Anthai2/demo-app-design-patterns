package com.observer;

public class Customer implements OrderObserver {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String orderStatus) {
        System.out.println("Customer [" + name + "]: Đã nhận được thông báo! Trạng thái đơn hàng của tôi hiện tại là: " + orderStatus);
    }
}
