package com.decorator;

import com.builder.Burger;

public class CheeseDecorator extends BurgerDecorator {
    public CheeseDecorator(Burger burger) {
        super(burger);
    }

    @Override
    public String getDescription() {
        return burger.getDescription() + " + Phô mai";
    }

    @Override
    public double getPrice() {
        return burger.getPrice() + 5000;
    }
}
