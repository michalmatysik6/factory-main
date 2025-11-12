package edu.io;

import java.util.HashMap;
import java.util.Map;

public class TokenFactory {
    private static final int DEFAULT_AMOUNT = 0;
    private static final int DEFAULT_DURABILITY = 0;
    
    private static EmptyToken emptyTokenInstance = null;
    private static Map<Integer, GoldToken> goldTokenPool = new HashMap<>();
    private static Map<Integer, FoodToken> foodTokenPool = new HashMap<>();
    
    public static EmptyToken createEmptyToken() {
        if (emptyTokenInstance == null) {
            emptyTokenInstance = new EmptyToken();
        }
        return emptyTokenInstance;
    }
    
    public static GoldToken createGoldToken() {
        return createGoldToken(DEFAULT_AMOUNT);
    }
    
    public static GoldToken createGoldToken(int amount) {
        return goldTokenPool.computeIfAbsent(amount, k -> new GoldToken(amount));
    }
    
    public static FoodToken createFoodToken() {
        return createFoodToken(DEFAULT_AMOUNT);
    }
    
    public static FoodToken createFoodToken(int amount) {
        return foodTokenPool.computeIfAbsent(amount, k -> new FoodToken(amount));
    }
    
    public static ShovelToken createShovelToken() {
        return new ShovelToken(DEFAULT_DURABILITY);
    }
    
    public static ShovelToken createShovelToken(int durability) {
        return new ShovelToken(durability);
    }
}