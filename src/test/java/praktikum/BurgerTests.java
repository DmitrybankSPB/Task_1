package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerTests {

    private Burger burger;

    @Mock
    Bun bun;

    @Mock
    Ingredient ingredient;

    @BeforeEach
    void setUp() {
        burger = new Burger();
    }

    @Test
    void setBunsShouldAssignBun(){
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    void addIngredientsShouldIncreaseListSize(){
        burger.addIngredient(ingredient);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    void removeIngredientsShouldRemoveIngredient(){
        burger.addIngredient(ingredient);
        burger.removeIngredient(0);
        assertEquals(0, burger.ingredients.size());
    }

    @Test
    void moveIngredientShouldChangePosition() {
        Ingredient ingredient2 = mock (Ingredient.class);
        burger.addIngredient(ingredient);
        burger.addIngredient(ingredient2);
        burger.moveIngredient(0, 1);
        assertEquals(ingredient, burger.ingredients.get(1));
    }

    @Test
    void getPriceShouldCalculateCorrectPrice() {

        when (bun.getPrice()).thenReturn(100f);
        when(ingredient.getPrice()).thenReturn(50f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        float expectedPrice = 100f * 2 + 50f;

        assertEquals(expectedPrice, burger.getPrice());
    }

    @Test
    void getReceiptShouldContainsBunAndIngredientsNames() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);

        when(ingredient.getPrice()).thenReturn(50f);
        when(ingredient.getName()).thenReturn("cutlet");
        when(ingredient.getType()).thenReturn(IngredientType.FILLING);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("black bun"));
        assertTrue(receipt.contains("cutlet"));
    }
}
