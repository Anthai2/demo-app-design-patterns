package com.observer;
import com.builder.Burger;
import java.util.ArrayList;
import java.util.List;
public class Order implements OrderSubject{
    private List<OrderObserver> observers = new ArrayList<>();
    private String status;
    private Burger burger;

    public Order(Burger burger){
        this.burger = burger;
        this.status = "CHỜ XỬ LÝ";
    }

    public Burger getBurger() {
        return burger;
    }

    public void setStatus(String status) {
        this.status = status;
        System.out.println("Order: Trạng thái đơn hàng đã đổi thành: " + status);
        notifyObservers();
    }
    @Override
    public void attach(OrderObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(status);
        }
    }


}
