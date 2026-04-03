package com.command;
import com.observer.Order;
public class PlaceOrderCommand implements OrderCommand {
    private Chef chef;
    private Order order;

    public PlaceOrderCommand(Chef chef, Order order) {
        this.chef = chef;
        this.order = order;
    }

    @Override
    public void execute(){
        System.out.println("Command: Đang gửi yêu cầu mua hàng");
        order.setStatus("ĐANG CHUẨN BỊ");
        chef.prepareOrder(order.getBurger().getDescription());
        order.setStatus("ĐÃ CHUẨN BỊ XONG!");
    }
}
