package com.strategy;

public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Strategy: Thanh toán " + amount + " VNĐ bằng THẺ TÍN DỤNG (Thẻ: " + cardNumber + ").");
    }
}
