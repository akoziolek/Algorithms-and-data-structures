import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class CookingBook {
    private final Graph<Ingredient> recipes;

    public CookingBook(){
        this.recipes = new Graph<>();
    }

    public static class Ingredient{
        private final String name;
        private int sumOfIngredients;
        public Ingredient(String name) {
            this.name = name;
            sumOfIngredients = 0;
        }

        @Override
        public String toString() {
            return name + " ";
        }

        public String getName() {
            return name;
        }

        public int getSumOfIngredients() {
            return sumOfIngredients;
        }

        public void setSumOfIngredients(int sumOfIngredients) {
            this.sumOfIngredients = sumOfIngredients;
        }
    }

    public static class Dish extends Ingredient{
        private final double amount;

        public Dish(String name, Double amount) {
            super(name);
            if(amount > 0){
                this.amount = amount;
            }
            else {
                throw new IllegalArgumentException("Waga dania musi byc wieksza od zera");
            }
        }

        @Override
        public String toString() {
            return super.toString() + " " + amount;
        }
    }


    public void addDish(Dish dish,  HashMap<Ingredient, Integer> ingredients){
        if(!recipes.hashMap.containsKey(dish)) {
            if (!ingredients.isEmpty()) {
                recipes.addVertex(dish);

                for (Map.Entry<Ingredient, Integer> entry : ingredients.entrySet()) {
                    Ingredient newIngredient = findIngredient(entry.getKey());

                    if (newIngredient == null) {
                        newIngredient = entry.getKey();
                        recipes.addVertex(newIngredient);
                    }

                    recipes.addEdge(dish, newIngredient, entry.getValue());
                    dish.setSumOfIngredients(dish.getSumOfIngredients() + entry.getValue());
                }
            }
            else {
                throw new IllegalArgumentException("Nie podano skladnikow dla przepisu");
            }
        }
        else{
            throw new IllegalArgumentException("Taki przepis juz istnieje");
        }
    }

    public void addNewSemiProductRecipe(Ingredient ingredient, HashMap<Ingredient, Integer> ingredients){
        if(recipes.hashMap.containsKey(ingredient) && !ingredients.isEmpty()) {

            for (Map.Entry<Ingredient, Integer> entry : ingredients.entrySet()) {
                Ingredient newIngredient = findIngredient(entry.getKey());

                if (newIngredient == null) {
                    newIngredient = entry.getKey();
                    recipes.addVertex(newIngredient);
                }

                recipes.addEdge(ingredient, newIngredient, entry.getValue());
                ingredient.sumOfIngredients += entry.getValue();
            }
        }
        else{
            throw new NoSuchElementException("Brak takiego skladnika");
        }
    }

    private Ingredient findIngredient(Ingredient ingredient){
        if(recipes.hashMap.containsKey(ingredient)) {
            for (Ingredient dish : recipes.hashMap.keySet()) {
                if (dish.equals(ingredient)) {
                    return dish;
                }
            }
        }
        return null;
    }

    public HashMap<Ingredient, Double> countUsedIngredients(HashMap<Dish, Integer> dishes, HashMap<Ingredient, Double> leftOvers){
        HashMap<Ingredient, Double> usedIngredients = new HashMap<>();

        if(!leftOvers.isEmpty()) {
            for (Map.Entry<Ingredient, Double> entry : leftOvers.entrySet()) {
                usedIngredients = countLeftovers(entry.getKey(), entry.getValue(), usedIngredients);
            }
        }

        if(!dishes.isEmpty()) {
            for (Map.Entry<Dish, Integer> entry : dishes.entrySet()) {
                usedIngredients = countDishes(entry.getKey(), entry.getValue(), entry.getKey().amount, usedIngredients);
            }
        }

        return usedIngredients;
    }
public HashMap<Ingredient, Double> countDishes(Ingredient component, int numberOfDishes, double amount, HashMap<Ingredient, Double> usedIngridients){
    if(recipes.hashMap.get(component).isEmpty() && !(component instanceof Dish)){
        usedIngridients.putIfAbsent(component, 0.0);
        usedIngridients.put(component, numberOfDishes * amount + usedIngridients.get(component));
    }
    else{
        for (Map.Entry<Ingredient, Integer> entry : recipes.hashMap.get(component).entrySet()) {
            usedIngridients = countDishes(entry.getKey(), numberOfDishes, amount * entry.getValue() / component.sumOfIngredients, usedIngridients);
        }
    }
    return usedIngridients;
}

    public HashMap<Ingredient, Double> countLeftovers(Ingredient component, double leftoverAmount,  HashMap<Ingredient, Double> usedIngridients){
        if(recipes.hashMap.get(component).isEmpty() && !(component instanceof Dish)){
            usedIngridients.putIfAbsent(component, 0.0);
            usedIngridients.put(component, usedIngridients.get(component) + leftoverAmount);
        }
        else{
            for (Map.Entry<Ingredient, Integer> entry : recipes.hashMap.get(component).entrySet()) {
                double rest = leftoverAmount * (double) entry.getValue() / component.sumOfIngredients;
                usedIngridients = countLeftovers(entry.getKey(), rest, usedIngridients);
            }
        }
        return usedIngridients;
    }


    public void printCookingBook(){
        recipes.printGraph();
    }
}
