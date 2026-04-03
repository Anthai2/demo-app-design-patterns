package com.state;

public interface OrderState {
    void next(OrderContext context);
    String getStatusText();
}
