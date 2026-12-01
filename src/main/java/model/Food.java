package model;

import model.constants.Discount;

public abstract class Food implements Discountable {
    private int amount; // сколько кг или штук в корзине
    private double price; // стоимость 1 единицы товара
    private boolean isVegetarian;

    public Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    @Override
    public int getDiscount() {
        return Discount.OTHER_DISCOUNT;
    }

    public double getPrice() {
        return price;
    }

    public double getAmount() {
        return amount;
    }
    public boolean isVegetarian() {
        return isVegetarian;
    }
}
