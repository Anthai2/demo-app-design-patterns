package com.strategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Strategy: Thanh toán " + amount + " VNĐ bằng TIỀN MẶT.");
    }
}
