package com.decorator;

import com.builder.Burger;

public class BaconDecorator extends BurgerDecorator {
    public BaconDecorator(Burger burger) {
        super(burger);
    }

    @Override
    public String getDescription() {
        return burger.getDescription() + " + Thịt xông khói";
    }

    @Override
    public double getPrice() {
        return burger.getPrice() + 10000;
    }
}