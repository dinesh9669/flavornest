package com.example.flavornest.data;

import java.util.HashMap;
import java.util.Map;

public class RecipeDataProvider {

    public static class RecipeDetail {
        public final String ingredients;
        public final String instructions;

        public RecipeDetail(String ingredients, String instructions) {
            this.ingredients = ingredients;
            this.instructions = instructions;
        }
    }

    private static final Map<String, RecipeDetail> recipeDetails = new HashMap<>();

    static {
        recipeDetails.put("Butter Chicken", new RecipeDetail(
                "- 500g chicken\n- 1 cup yogurt\n- 2 tbsp butter\n- Onion, tomato, cream\n- Spices (garam masala, chili, turmeric)",
                "1. Marinate chicken in yogurt and spices.\n2. Cook onions & tomatoes into a masala.\n3. Add chicken, cook through.\n4. Stir in cream & butter.\n5. Garnish with coriander."
        ));

        recipeDetails.put("Paneer Tikka", new RecipeDetail(
                "- 250g paneer\n- 1/2 cup curd\n- Red chili, turmeric, garam masala\n- Onion, capsicum, lemon juice",
                "1. Mix curd with spices and lemon.\n2. Marinate paneer and veggies.\n3. Skewer & grill until golden.\n4. Serve hot with mint chutney."
        ));

        recipeDetails.put("Masala Dosa", new RecipeDetail(
                "- Dosa batter\n- Boiled potatoes\n- Mustard seeds, curry leaves\n- Turmeric, green chili, onion",
                "1. Prepare spiced potato filling.\n2. Spread batter on hot tawa.\n3. Add filling, fold & roast.\n4. Serve with chutney and sambar."
        ));

        recipeDetails.put("Chole Bhature", new RecipeDetail(
                "- Chickpeas\n- Onion, tomato, ginger garlic\n- Bhatura dough (maida + curd)\n- Spices (amchur, cumin)",
                "1. Pressure cook chickpeas.\n2. Cook masala with onion & tomato.\n3. Add spices and simmer.\n4. Fry bhaturas and serve hot."
        ));

        recipeDetails.put("Veg Biryani", new RecipeDetail(
                "- Basmati rice\n- Mixed veggies\n- Yogurt, fried onions\n- Whole spices (bay leaf, cardamom)",
                "1. Sauté spices and veggies.\n2. Layer rice and veggie masala.\n3. Cook on dum with lid sealed.\n4. Serve with raita."
        ));

        recipeDetails.put("Margherita Pizza", new RecipeDetail(
                "- Pizza dough\n- Tomato sauce\n- Mozzarella\n- Fresh basil, olive oil",
                "1. Roll dough & spread sauce.\n2. Top with mozzarella.\n3. Bake until crust browns.\n4. Add basil and drizzle oil."
        ));

        recipeDetails.put("Fettuccine Alfredo", new RecipeDetail(
                "- Fettuccine pasta\n- Butter, cream\n- Garlic, parmesan\n- Salt, pepper",
                "1. Cook pasta al dente.\n2. Melt butter, sauté garlic.\n3. Add cream & cheese.\n4. Toss pasta & serve hot."
        ));

        recipeDetails.put("Lasagna", new RecipeDetail(
                "- Lasagna sheets\n- Minced meat or veg\n- Tomato sauce, white sauce\n- Cheese layers",
                "1. Cook filling & sauces.\n2. Layer sheets with sauce & cheese.\n3. Bake 30 mins.\n4. Rest before slicing."
        ));

        recipeDetails.put("Caprese Salad", new RecipeDetail(
                "- Tomato slices\n- Fresh mozzarella\n- Basil leaves\n- Olive oil, balsamic",
                "1. Arrange tomato & cheese alternately.\n2. Top with basil.\n3. Drizzle olive oil & vinegar."
        ));

        recipeDetails.put("Spaghetti Bolognese", new RecipeDetail(
                "- Spaghetti\n- Ground meat\n- Onion, garlic, tomato paste\n- Herbs, parmesan",
                "1. Cook meat with onion & garlic.\n2. Add tomato paste, simmer.\n3. Toss with spaghetti.\n4. Serve with cheese."
        ));

        recipeDetails.put("Tacos", new RecipeDetail(
                "- Taco shells\n- Spiced minced meat or beans\n- Lettuce, salsa, cheese",
                "1. Warm taco shells.\n2. Add filling.\n3. Top with veggies & cheese.\n4. Serve immediately."
        ));

        recipeDetails.put("Quesadilla", new RecipeDetail(
                "- Tortilla\n- Cheese\n- Bell pepper, onion\n- Seasonings",
                "1. Spread cheese & filling.\n2. Fold tortilla & cook until crispy.\n3. Slice & serve with salsa."
        ));

        recipeDetails.put("Burrito", new RecipeDetail(
                "- Flour tortilla\n- Rice, beans\n- Chicken or paneer\n- Lettuce, cheese, sour cream",
                "1. Layer ingredients on tortilla.\n2. Wrap tightly.\n3. Grill or heat before serving."
        ));

        recipeDetails.put("Nachos", new RecipeDetail(
                "- Tortilla chips\n- Melted cheese\n- Jalapeños, salsa\n- Sour cream, beans",
                "1. Layer chips and toppings.\n2. Melt cheese under grill.\n3. Serve with dips."
        ));

        recipeDetails.put("Enchiladas", new RecipeDetail(
                "- Corn tortillas\n- Spicy filling\n- Enchilada sauce\n- Cheese",
                "1. Roll filling in tortillas.\n2. Place in tray, pour sauce.\n3. Top with cheese & bake."
        ));

        recipeDetails.put("Fried Rice", new RecipeDetail(
                "- Cooked rice\n- Veggies\n- Soy sauce, garlic\n- Egg (optional)",
                "1. Sauté garlic & veggies.\n2. Add rice & soy sauce.\n3. Toss until heated through.\n4. Add scrambled egg if desired."
        ));

        recipeDetails.put("Kung Pao Chicken", new RecipeDetail(
                "- Diced chicken\n- Bell peppers, peanuts\n- Soy, vinegar, chili sauce",
                "1. Stir-fry chicken.\n2. Add veggies & sauce.\n3. Toss peanuts & serve with rice."
        ));

        recipeDetails.put("Spring Rolls", new RecipeDetail(
                "- Spring roll wrappers\n- Stir-fried veggies\n- Oil for frying",
                "1. Fill wrappers with veggies.\n2. Roll & seal.\n3. Deep-fry until crisp.\n4. Serve with sweet chili sauce."
        ));

        recipeDetails.put("Chow Mein", new RecipeDetail(
                "- Noodles\n- Veggies\n- Soy sauce, vinegar\n- Garlic, spring onion",
                "1. Boil noodles.\n2. Stir-fry veggies & sauce.\n3. Add noodles & toss well."
        ));

        recipeDetails.put("Sweet and Sour Pork", new RecipeDetail(
                "- Pork cubes\n- Pineapple, bell pepper\n- Sweet & sour sauce\n- Cornstarch",
                "1. Fry pork until golden.\n2. Sauté veggies.\n3. Add sauce & mix pork back.\n4. Cook till thickened."
        ));

        recipeDetails.put("Cheeseburger", new RecipeDetail(
                "- Burger buns\n- Beef patty\n- Cheese slice\n- Lettuce, tomato, sauce",
                "1. Grill patty.\n2. Place on bun with toppings.\n3. Melt cheese and serve hot."
        ));

        recipeDetails.put("Hot Dog", new RecipeDetail(
                "- Hot dog bun\n- Sausage\n- Mustard, ketchup, onion",
                "1. Grill sausage.\n2. Place in bun.\n3. Add toppings as desired."
        ));

        recipeDetails.put("Mac & Cheese", new RecipeDetail(
                "- Elbow macaroni\n- Cheese sauce\n- Milk, butter, flour",
                "1. Cook pasta.\n2. Make cheese sauce.\n3. Mix together & bake (optional)."
        ));

        recipeDetails.put("BBQ Dish", new RecipeDetail(
                "- Boneless chicken or paneer\n- BBQ sauce\n- Olive oil\n- Garlic, smoked paprika, chili flakes",
                "1. Marinate chicken or paneer with BBQ sauce, garlic & spices.\n" +
                        "2. Let it rest for 30 mins.\n" +
                        "3. Grill on high heat for charred edges.\n" +
                        "4. Baste with extra BBQ sauce while cooking.\n" +
                        "5. Serve with grilled corn or salad."
        ));


        recipeDetails.put("Caesar Salad", new RecipeDetail(
                "- Romaine lettuce\n- Croutons\n- Caesar dressing\n- Parmesan",
                "1. Toss lettuce with dressing.\n2. Add croutons.\n3. Top with shaved parmesan."
        ));

    }

    public static RecipeDetail getDetailsFor(String recipeName) {
        return recipeDetails.get(recipeName);
    }
}
