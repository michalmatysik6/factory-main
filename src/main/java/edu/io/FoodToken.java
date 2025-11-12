package edu.io;

public class FoodToken extends Token {
    private final int amount;

    public FoodToken(int amount) {
        super("Food");
        this.amount = amount;
    }

    public int amount() {
        return amount;
    }
}