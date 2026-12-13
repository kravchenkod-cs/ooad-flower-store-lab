package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Adds 4 to the price. */
public class BasketDecorator extends ItemDecorator {
    public BasketDecorator(Item item) {
        super(item);
    }

    @Override
    protected double extraPrice() {
        return 4;
    }

    @Override
    protected String extraDescription() {
        return "in a basket";
    }
}
