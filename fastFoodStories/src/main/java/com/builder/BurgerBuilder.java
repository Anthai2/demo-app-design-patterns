package com.builder;

public class BurgerBuilder {

    private String breadType = "Bánh mì";
    private String meatType = "Thịt bò";

    public BurgerBuilder setBreadType(String breadType) {
        this.breadType = breadType;
        System.out.print("Builder: Chọn loại bánh: " + breadType);
        return this;
    }

    public BurgerBuilder setMeatType(String meatType) {
        this.meatType = meatType;
        System.out.print("Builder: Chọn loại thịt: " + meatType);
        return this;
    }

    public Burger build() {
        System.out.print("\nĐang tạo bánh mì\n");
        return new BasicBurger(breadType, meatType);
    }

}
