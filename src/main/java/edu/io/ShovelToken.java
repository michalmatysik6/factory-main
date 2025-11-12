package edu.io;

public class ShovelToken extends Token {
    private final int durability;

    public ShovelToken(int durability) {
        super("Shovel");
        this.durability = durability;
    }

    public int durability() {
        return durability;
    }
}