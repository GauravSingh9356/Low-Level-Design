package Creational.Builder;

import java.util.List;

public class BurgerMeal {
    // Necessary Parameters
    private final String bunType;
    private final String patty;

    // Optional Parameters
    private final boolean cheese;
    private final List<String> toppings;

    public BurgerMeal(BurgerBuilder burgerBuilder) {
        this.bunType = burgerBuilder.bunType;
        this.patty = burgerBuilder.patty;
        this.cheese = burgerBuilder.cheese;
        this.toppings = burgerBuilder.toppings;
    }

    public static class BurgerBuilder {
        // Necessary Parameters
        private final String bunType;
        private final String patty;

        // Optional Parameters
        private boolean cheese;
        private List<String> toppings;

        public BurgerBuilder(String bunType, String patty) {
            this.bunType = bunType;
            this.patty = patty;
        }

        public BurgerBuilder withCheese(boolean cheese) {
            this.cheese = cheese;
            return this;
        }

        public BurgerBuilder withToppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        public BurgerMeal build() {
            return new BurgerMeal(this);
        }
    }
}
