package com.state;

public class PreparingState implements OrderState {
    @Override
    public void next(OrderContext context) {
        System.out.println("State: Chuyen tu DANG CHUAN BI sang HOAN TAT.");
        context.setState(new CompletedState());
    }

    @Override
    public String getStatusText() {
        return "DANG CHUAN BI";
    }
}
