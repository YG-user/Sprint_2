import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Food meat = new Meat(5, 100.0);
        Food apple1 = new Apple(10, 50.0, Colour.RED);
        Food apple2 = new Apple(8, 60.0, Colour.GREEN);
        Food[] foods = {meat, apple1, apple2};
        ShoppingCart shoppingCart = new ShoppingCart(foods);
        System.out.println(shoppingCart.getPriceCountWithoutDiscount());
        System.out.println(shoppingCart.getPriceCountWithDiscount());
        System.out.println(shoppingCart.getPriceIsVegetarian());
    }

}
