package com;

import com.builder.Burger;
import com.builder.BurgerBuilder;
import com.command.Chef;
import com.command.OrderCommand;
import com.command.PlaceOrderCommand;
import com.decorator.BaconDecorator;
import com.decorator.CheeseDecorator;
import com.observer.Customer;
import com.observer.Order;
import com.proxy.SecurePaymentProxy;
import com.singleton.FastFoodStore;
import com.state.OrderContext;
import com.strategy.CashPayment;
import com.strategy.CreditCardPayment;
import com.strategy.PaymentStrategy;

public class Main {
    public static void main(String[] args) {
        System.out.println("============ FAST FOOD STORIES ============");

        System.out.println("1. SINGLETON");
        FastFoodStore fastFoodStore = FastFoodStore.getInstance();
        fastFoodStore.openStore();
        System.out.println();

        System.out.println("2. BUILDER");
        Burger baseBurger = new BurgerBuilder()
                .setBreadType("Banh mi me")
                .setMeatType("Ga chien gion")
                .build();
        System.out.println("Burger sau khi tao: " + baseBurger.getDescription() + " | Gia: " + baseBurger.getPrice());
        System.out.println();

        System.out.println("3. DECORATOR");
        Burger myBurger = new CheeseDecorator(baseBurger);
        myBurger = new BaconDecorator(myBurger);
        System.out.println("Burger sau khi them topping: " + myBurger.getDescription() + " | Tong tien: " + myBurger.getPrice());
        System.out.println();

        System.out.println("4. OBSERVER");
        Order order = new Order(myBurger);
        Customer customer = new Customer("An Thai");
        order.attach(customer);
        System.out.println("Khach hang da dang ky theo doi don hang.");
        System.out.println();

        System.out.println("5. COMMAND");
        Chef chef = new Chef();
        OrderCommand placeOrderCommand = new PlaceOrderCommand(chef, order);
        placeOrderCommand.execute();
        System.out.println();

        System.out.println("6. STATE");
        OrderContext orderContext = new OrderContext();
        orderContext.printCurrentState();
        orderContext.nextState();
        orderContext.printCurrentState();
        orderContext.nextState();
        orderContext.printCurrentState();
        orderContext.nextState();
        System.out.println();

        System.out.println("7. STRATEGY");
        double totalAmount = order.getBurger().getPrice();
        PaymentStrategy cashPayment = new CashPayment();
        cashPayment.pay(totalAmount);
        PaymentStrategy creditCardPayment = new CreditCardPayment("123456789");
        creditCardPayment.pay(totalAmount);
        System.out.println();

        System.out.println("8. PROXY");
        PaymentStrategy secureCashPayment = new SecurePaymentProxy(new CashPayment());
        secureCashPayment.pay(totalAmount);
        System.out.println("Da xong!");
    }
}
