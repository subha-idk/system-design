package design.lld.structural.decorator.toppings;

import design.lld.structural.decorator.basepizza.BasePizza;

public class ExtraCheese extends ToppingDecorator {
    BasePizza basePizza;
    public ExtraCheese(BasePizza pizza) {
        this.basePizza = pizza;
    }
    @Override
    public int cost() {
        return basePizza.cost()+40;
    }
}
