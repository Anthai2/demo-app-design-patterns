package com.proxy;

import com.strategy.PaymentStrategy;

public class SecurePaymentProxy implements PaymentStrategy {
    private final PaymentStrategy paymentStrategy;

    public SecurePaymentProxy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Proxy: Kiem tra giao dich truoc khi thanh toan.");

        if (amount <= 0) {
            System.out.println("Proxy: So tien khong hop le. Huy giao dich.");
            return;
        }

        paymentStrategy.pay(amount);
        System.out.println("Proxy: Giao dich da duoc ghi nhan.");
    }
}
