package com.state;

public class CompletedState implements OrderState {
    @Override
    public void next(OrderContext context) {
        System.out.println("State: Don hang da HOAN TAT, khong chuyen tiep nua.");
    }

    @Override
    public String getStatusText() {
        return "HOAN TAT";
    }
}
