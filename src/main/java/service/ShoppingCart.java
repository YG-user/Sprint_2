package service;

import model.Food;

public class ShoppingCart {
    public Food[] foods;
    public ShoppingCart(Food[] foods) { // конструктор создает объект - корзину с объектами класса Food
        this.foods = foods;
    }
    public double getPriceCountWithoutDiscount() { // общая сумма товаров без скидки
        double fullPrice = 0.0;
        for (int i = 0; i < foods.length; i++) {
            fullPrice = fullPrice + foods[i].getPrice() * foods[i].getAmount();
        }
        return fullPrice;
    }

    public double getPriceCountWithDiscount() { // общая сумма товаров со скидкой
        double fullPrice = 0.0;
        for (int i = 0; i < foods.length; i++) {
            double priceVsAmount = foods[i].getPrice() * foods[i].getAmount(); // цена за количество товара
            double priceDiscount = priceVsAmount / 100 * foods[i].getDiscount(); // сумма скидки на товар
            fullPrice = fullPrice + (priceVsAmount - priceDiscount);
        }
        return fullPrice;
    }

    public double getPriceIsVegetarian() { // общая сумма вегетарианских товаров без скидки
        double fullPrice = 0.0;
        for (int i = 0; i < foods.length; i++) {
            if (foods[i].isVegetarian()) {
                fullPrice = fullPrice + foods[i].getPrice() * foods[i].getAmount();
            }
        }
        return fullPrice;
    }

}
