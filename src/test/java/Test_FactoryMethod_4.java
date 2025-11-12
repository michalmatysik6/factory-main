import edu.io.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Test_FactoryMethod_4 {

    @Test
    void empty_token_is_singleton() {
        EmptyToken token1 = TokenFactory.createEmptyToken();
        EmptyToken token2 = TokenFactory.createEmptyToken();
        Assertions.assertSame(token1, token2);
    }

    @Test
    void gold_tokens_with_same_amount_are_same_instance() {
        GoldToken token1 = TokenFactory.createGoldToken(5);
        GoldToken token2 = TokenFactory.createGoldToken(5);
        Assertions.assertSame(token1, token2);
    }

    @Test
    void gold_tokens_with_different_amount_are_different_instances() {
        GoldToken token1 = TokenFactory.createGoldToken(5);
        GoldToken token2 = TokenFactory.createGoldToken(10);
        Assertions.assertNotSame(token1, token2);
    }

    @Test
    void food_tokens_with_same_amount_are_same_instance() {
        FoodToken token1 = TokenFactory.createFoodToken(5);
        FoodToken token2 = TokenFactory.createFoodToken(5);
        Assertions.assertSame(token1, token2);
    }

    @Test
    void food_tokens_with_different_amount_are_different_instances() {
        FoodToken token1 = TokenFactory.createFoodToken(5);
        FoodToken token2 = TokenFactory.createFoodToken(10);
        Assertions.assertNotSame(token1, token2);
    }

    @Test
    void shovel_tokens_are_always_new_instances() {
        ShovelToken token1 = TokenFactory.createShovelToken(5);
        ShovelToken token2 = TokenFactory.createShovelToken(5);
        Assertions.assertNotSame(token1, token2);
    }
}