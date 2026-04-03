package com.state;

public class OrderContext {
    private OrderState state;

    public OrderContext() {
        this.state = new PendingState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void nextState() {
        state.next(this);
    }

    public void printCurrentState() {
        System.out.println("State: Don hang hien tai dang o trang thai -> " + state.getStatusText());
    }
}
