package com.singleton;

public class FastFoodStore {

    private static FastFoodStore instance;
    private String storeName;

    private FastFoodStore(){
        this.storeName = "Cửa hàng thức ăn nhanh An Thái";
        System.out.print("Mở cửa đón khách\n");
    }

    public static FastFoodStore getInstance(){
        if(instance == null){
            instance = new FastFoodStore();
        }
        return instance;
    }

    public void openStore(){
        System.out.print("Sẵn sàng phục vụ quý khách");
    }
}
