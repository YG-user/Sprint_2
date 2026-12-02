package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food {
    String colour;
    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public int getDiscount() { // считаем размер скидки в зависимости от цвета яблок
        if (Colour.RED.equals(colour)) {
            return Discount.APPLE_RED_DISCOUNT;
        }
        return Discount.OTHER_DISCOUNT;
    }
}
