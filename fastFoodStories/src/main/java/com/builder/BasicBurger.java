package com.builder;

public class BasicBurger implements Burger{

    private String breadType;
    private String meatType;

    public BasicBurger(String breadType, String meatType){
        this.breadType=breadType;
        this.meatType=meatType;
    }

    @Override
    public  String getDescription(){
        return "\nBurger loại: " + breadType + "- Thịt: " + meatType;
    }
    @Override
    public double getPrice(){
        return 30000;
    }

}
