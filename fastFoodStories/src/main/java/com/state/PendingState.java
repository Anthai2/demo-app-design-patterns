package com.state;

public class PendingState implements OrderState {
    @Override
    public void next(OrderContext context) {
        System.out.println("State: Chuyen tu CHO XU LY sang DANG CHUAN BI.");
        context.setState(new PreparingState());
    }

    @Override
    public String getStatusText() {
        return "CHO XU LY";
    }
}
