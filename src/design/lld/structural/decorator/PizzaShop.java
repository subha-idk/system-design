package design.lld.structural.decorator;

import design.lld.structural.decorator.basepizza.BasePizza;
import design.lld.structural.decorator.basepizza.Farmhouse;
import design.lld.structural.decorator.basepizza.Margherita;
import design.lld.structural.decorator.toppings.ExtraCheese;
import design.lld.structural.decorator.toppings.Mushroom;
import design.lld.structural.decorator.toppings.ToppingDecorator;

public class PizzaShop {
    public static void main(String[] args) {
        BasePizza pizza = new Farmhouse();
        ToppingDecorator toppingsPizza = new ExtraCheese(new Mushroom(new Margherita()));
        System.out.println("PizzaShop PizzaShop");
        System.out.println("Farmhouse pizza :"+pizza.cost());
        System.out.println("Toppings Pizza: "+toppingsPizza.cost());
    }

}
