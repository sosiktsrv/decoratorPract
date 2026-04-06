package org.example.dish;

public abstract class DishDecorator implements Dish {
    private final Dish wrappee;

    public DishDecorator(Dish wrappee) {
        this.wrappee = wrappee;
    }

    protected Dish Wrappee() {
        return wrappee;
    }
}