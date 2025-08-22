package design.lld.structural.decorator.toppings;

import design.lld.structural.decorator.basepizza.BasePizza;

public class Mushroom extends ToppingDecorator {
    BasePizza basePizza;
    public Mushroom(BasePizza pizza) {
        this.basePizza = pizza;
    }
    @Override
    public int cost() {
        return basePizza.cost()+55;
    }
}
