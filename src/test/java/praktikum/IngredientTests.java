package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTests {
    @ParameterizedTest
    @CsvSource({
            "SAUCE, hot sauce, 100",
            "FILLING, cutlet, 200"
    })
    void ingredientShouldReturnCorrectFields(String type, String name, float price) {

        Ingredient ingredient = new Ingredient(
                IngredientType.valueOf(type),
                name,
                price
        );

        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice());
        assertEquals(IngredientType.valueOf(type), ingredient.getType());
    }
}
