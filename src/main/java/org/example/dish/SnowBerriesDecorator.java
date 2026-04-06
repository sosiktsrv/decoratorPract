package org.example.dish;

public class SnowBerriesDecorator extends DishDecorator {

    public SnowBerriesDecorator(Dish wrappee) {
        super(wrappee);
    }

    @Override
    public String getDescription() {
        return super.Wrappee().getDescription() + " + Снежные ягоды";
    }

    @Override
    public int getCost() {
        return super.Wrappee().getCost() + 5;
    }
}