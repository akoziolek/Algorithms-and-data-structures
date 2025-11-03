import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        CookingBook cookingBook = new CookingBook();

        HashMap<CookingBook.Ingredient, Integer> skladnikiNalesniki = new HashMap<>();

        CookingBook.Ingredient ciastoNalesniki = new CookingBook.Ingredient("ciasto na nalesniki");
        skladnikiNalesniki.put(ciastoNalesniki, 3);

        CookingBook.Ingredient jablkaZCynamonem = new CookingBook.Ingredient("jablka z cynamonem");
        skladnikiNalesniki.put(jablkaZCynamonem, 1);

        CookingBook.Dish nalesniki = new CookingBook.Dish("Nalesniki z jablkami", 400.0);
        cookingBook.addDish(nalesniki, skladnikiNalesniki);

        HashMap<CookingBook.Ingredient, Integer> skladnikiCiastoNalesniki = new HashMap<>();

        CookingBook.Ingredient maka = new CookingBook.Ingredient("maka");
        skladnikiCiastoNalesniki.put(maka, 4);

        CookingBook.Ingredient proszekDoPieczenia = new CookingBook.Ingredient("proszek do pieczenia");
        skladnikiCiastoNalesniki.put(proszekDoPieczenia, 1);

        CookingBook.Ingredient mleko = new CookingBook.Ingredient("mleko");
        skladnikiCiastoNalesniki.put(mleko, 3);

        CookingBook.Ingredient jajko = new CookingBook.Ingredient("jajko");
        skladnikiCiastoNalesniki.put(jajko, 2);

        cookingBook.addNewSemiProductRecipe(ciastoNalesniki, skladnikiCiastoNalesniki);

        HashMap<CookingBook.Ingredient, Integer> skladnikiJablkaZCynamonem = new HashMap<>();

        CookingBook.Ingredient jablka = new CookingBook.Ingredient("jablka");
        skladnikiJablkaZCynamonem.put(jablka, 5);

        HashMap<CookingBook.Ingredient, Integer> karmelSkladniki = new HashMap<>();
        CookingBook.Ingredient karmel = new CookingBook.Ingredient("karmel");
        skladnikiJablkaZCynamonem.put(karmel, 5);

        CookingBook.Ingredient cukier = new CookingBook.Ingredient("cukier");
        karmelSkladniki.put(cukier, 2);

        CookingBook.Ingredient cynamon = new CookingBook.Ingredient("cynamon");
        karmelSkladniki.put(cynamon, 1);

        CookingBook.Ingredient maslo = new CookingBook.Ingredient("maslo");
        karmelSkladniki.put(maslo, 2);

        cookingBook.addNewSemiProductRecipe(jablkaZCynamonem, skladnikiJablkaZCynamonem);
        cookingBook.addNewSemiProductRecipe(karmel, karmelSkladniki);


        HashMap<CookingBook.Ingredient, Integer> owsiankaZJablkami = new HashMap<>();
        CookingBook.Ingredient owsianka = new CookingBook.Ingredient("owsianka");
        owsiankaZJablkami.put(owsianka, 5);

        owsiankaZJablkami.put(jablkaZCynamonem, 4);

        CookingBook.Ingredient czekolada = new CookingBook.Ingredient("czekolada");
        owsiankaZJablkami.put(czekolada, 1);

        CookingBook.Dish owsiankaZJabklami = new CookingBook.Dish("owsianka z jabklami", 400.0);
        cookingBook.addDish(owsiankaZJabklami, owsiankaZJablkami);

        HashMap<CookingBook.Ingredient, Integer> skladnikiOwsianka = new HashMap<>();

        CookingBook.Ingredient platkiOwsiane = new CookingBook.Ingredient("platki owsiane");
        skladnikiOwsianka.put(platkiOwsiane, 5);

        skladnikiOwsianka.put(mleko, 3);

        CookingBook.Ingredient chia = new CookingBook.Ingredient("chia");
        skladnikiOwsianka.put(chia, 1);

        skladnikiOwsianka.put(cukier, 1);

        cookingBook.addNewSemiProductRecipe(owsianka, skladnikiOwsianka);

        System.out.println("Dostepne przepisy");
        cookingBook.printCookingBook();

        HashMap<CookingBook.Dish, Integer> dishes = new HashMap<>();
        dishes.put(nalesniki, 10);
        dishes.put(owsiankaZJabklami, 1);

        HashMap<CookingBook.Ingredient, Double> leftovers = new HashMap<>();
        leftovers.put(jablkaZCynamonem, 400.0);

        System.out.println("Zakupione skladniki w gramach:");
        System.out.println(cookingBook.countUsedIngredients(dishes, leftovers));
    }
}