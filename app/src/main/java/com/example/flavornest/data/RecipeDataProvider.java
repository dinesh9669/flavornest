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
                "Ingredients:\n" +
                        "- 500g boneless chicken (preferably thighs), cut into chunks\n" +
                        "- 1 cup plain yogurt\n" +
                        "- 2 tablespoons ginger-garlic paste\n" +
                        "- 1 teaspoon red chili powder\n" +
                        "- 1 teaspoon turmeric powder\n" +
                        "- 1 teaspoon garam masala\n" +
                        "- Salt to taste\n" +
                        "- 2 tablespoons butter\n" +
                        "- 2 medium onions, finely chopped\n" +
                        "- 2 large tomatoes, pureed\n" +
                        "- 1/2 cup fresh cream\n" +
                        "- Fresh coriander leaves for garnish",

                "Instructions:\n" +
                        "1. In a large bowl, combine yogurt, ginger-garlic paste, red chili powder, turmeric, garam masala, and salt. Add chicken pieces and mix well. Cover and marinate in the refrigerator for at least 2 hours or overnight.\n" +
                        "2. Heat 1 tablespoon butter in a pan over medium heat. Add chopped onions and sauté until golden brown.\n" +
                        "3. Add the tomato puree and cook until the mixture thickens and the oil separates.\n" +
                        "4. Add the marinated chicken to the pan and cook until the chicken is fully cooked and tender.\n" +
                        "5. Stir in the cream and remaining butter. Let it simmer for 5 minutes. Adjust seasoning if necessary.\n" +
                        "6. Garnish with chopped coriander leaves and serve hot with naan or rice."
        ));

        recipeDetails.put("Paneer Tikka", new RecipeDetail(
                "Ingredients:\n" +
                        "- 250g paneer, cut into cubes\n" +
                        "- 1/2 cup thick yogurt\n" +
                        "- 1 teaspoon red chili powder\n" +
                        "- 1/2 teaspoon turmeric powder\n" +
                        "- 1 teaspoon garam masala\n" +
                        "- 1 tablespoon ginger-garlic paste\n" +
                        "- 1 tablespoon lemon juice\n" +
                        "- 1 onion and 1 capsicum, diced\n" +
                        "- Salt to taste\n" +
                        "- Skewers for grilling",

                "Instructions:\n" +
                        "1. In a bowl, mix yogurt with red chili powder, turmeric, garam masala, ginger-garlic paste, lemon juice, and salt to make the marinade.\n" +
                        "2. Add paneer cubes, onions, and capsicum to the marinade. Mix gently and let it sit for 1-2 hours.\n" +
                        "3. Thread the marinated ingredients onto skewers.\n" +
                        "4. Grill on a pan or barbecue until golden and charred, turning occasionally.\n" +
                        "5. Serve hot with mint chutney and lemon wedges."
        ));

        recipeDetails.put("Masala Dosa", new RecipeDetail(
                "Ingredients:\n" +
                        "- Dosa batter (made from fermented rice and urad dal)\n" +
                        "- 3-4 boiled potatoes, mashed\n" +
                        "- 1 tablespoon oil\n" +
                        "- 1 teaspoon mustard seeds\n" +
                        "- 8-10 curry leaves\n" +
                        "- 1 green chili, chopped\n" +
                        "- 1 onion, finely chopped\n" +
                        "- 1/2 teaspoon turmeric powder\n" +
                        "- Salt to taste",

                "Instructions:\n" +
                        "1. Heat oil in a pan and add mustard seeds. Once they splutter, add curry leaves and green chili.\n" +
                        "2. Add chopped onion and sauté until translucent.\n" +
                        "3. Add turmeric powder and mashed potatoes. Mix well and cook for a few minutes. Set aside.\n" +
                        "4. Heat a non-stick tawa and pour a ladleful of dosa batter, spreading it thin.\n" +
                        "5. Drizzle oil around the edges and cook till golden.\n" +
                        "6. Place the potato filling in the center, fold the dosa, and serve hot with chutney and sambar."
        ));

        recipeDetails.put("Chole Bhature", new RecipeDetail(
                "Ingredients:\n" +
                        "- 1 cup chickpeas (soaked overnight)\n" +
                        "- 2 onions, chopped\n" +
                        "- 2 tomatoes, pureed\n" +
                        "- 1 tablespoon ginger-garlic paste\n" +
                        "- 1 teaspoon cumin seeds\n" +
                        "- 1 teaspoon amchur (dry mango) powder\n" +
                        "- 1/2 teaspoon turmeric powder\n" +
                        "- 1 teaspoon garam masala\n" +
                        "- Salt to taste\n" +
                        "- For Bhature: 2 cups maida, 1/2 cup curd, 1/2 teaspoon baking soda, salt, oil for deep frying",

                "Instructions:\n" +
                        "1. Pressure cook soaked chickpeas until soft.\n" +
                        "2. Heat oil in a pan, add cumin seeds, then onions. Sauté till golden.\n" +
                        "3. Add ginger-garlic paste and cook till raw smell disappears.\n" +
                        "4. Add tomato puree and spices. Cook till oil separates.\n" +
                        "5. Add chickpeas, mash a few, and simmer to desired consistency.\n" +
                        "6. For bhature, knead a soft dough using ingredients. Let rest for 2 hours.\n" +
                        "7. Roll out and deep fry till puffed and golden. Serve with chole."
        ));

        recipeDetails.put("Veg Biryani", new RecipeDetail(
                "Ingredients:\n" +
                        "- 1.5 cups basmati rice, soaked\n" +
                        "- 1 cup mixed vegetables (carrot, beans, peas, potato)\n" +
                        "- 2 onions, sliced and fried\n" +
                        "- 1/2 cup yogurt\n" +
                        "- Whole spices (bay leaf, cardamom, cloves, cinnamon)\n" +
                        "- 1 teaspoon biryani masala\n" +
                        "- 2 tablespoons ghee or oil\n" +
                        "- Fresh coriander and mint leaves\n" +
                        "- Salt to taste",

                "Instructions:\n" +
                        "1. Cook soaked rice till 70% done, drain and set aside.\n" +
                        "2. Heat ghee in a pan, sauté whole spices and add vegetables.\n" +
                        "3. Add yogurt, biryani masala, salt, and a portion of fried onions. Cook till veggies are tender.\n" +
                        "4. In a heavy-bottomed pot, layer rice and vegetable masala alternately.\n" +
                        "5. Top with remaining fried onions, coriander, and mint.\n" +
                        "6. Cover with tight lid and cook on low heat for 20 minutes (dum). Serve hot with raita."
        ));


        recipeDetails.put("Margherita Pizza", new RecipeDetail(
                "Ingredients:\n" +
                        "- 1 portion pizza dough (store-bought or homemade)\n" +
                        "- 1/2 cup tomato sauce (seasoned with garlic, olive oil, and oregano)\n" +
                        "- 200g fresh mozzarella cheese, sliced\n" +
                        "- Fresh basil leaves\n" +
                        "- Extra virgin olive oil\n" +
                        "- Salt to taste",

                "Instructions:\n" +
                        "1. Preheat the oven to 220°C (428°F).\n" +
                        "2. Roll out the pizza dough into a thin base and place on a baking tray or pizza stone.\n" +
                        "3. Spread an even layer of tomato sauce over the base.\n" +
                        "4. Arrange mozzarella slices on top and season with a pinch of salt.\n" +
                        "5. Bake for 12–15 minutes or until the crust is golden and cheese is bubbling.\n" +
                        "6. Remove from oven, top with fresh basil leaves, and drizzle olive oil before serving."
        ));

        recipeDetails.put("Fettuccine Alfredo", new RecipeDetail(
                "Ingredients:\n" +
                        "- 250g fettuccine pasta\n" +
                        "- 2 tablespoons unsalted butter\n" +
                        "- 3 garlic cloves, minced\n" +
                        "- 1 cup heavy cream\n" +
                        "- 1 cup grated parmesan cheese\n" +
                        "- Salt and black pepper to taste\n" +
                        "- Fresh parsley for garnish (optional)",

                "Instructions:\n" +
                        "1. Boil fettuccine in salted water until al dente. Reserve 1/2 cup of pasta water and drain.\n" +
                        "2. In a large skillet, melt butter over medium heat. Sauté minced garlic until fragrant.\n" +
                        "3. Pour in the cream, bring to a simmer, and cook for 2-3 minutes.\n" +
                        "4. Add parmesan cheese, stirring until the sauce thickens. Season with salt and pepper.\n" +
                        "5. Toss in the cooked fettuccine, adding reserved pasta water if needed to loosen the sauce.\n" +
                        "6. Garnish with parsley and serve hot."
        ));

        recipeDetails.put("Lasagna", new RecipeDetail(
                "Ingredients:\n" +
                        "- 6-8 lasagna sheets (pre-cooked or boil as needed)\n" +
                        "- 400g minced meat (or vegetables for veg version)\n" +
                        "- 2 cups tomato sauce\n" +
                        "- 1 cup béchamel (white) sauce\n" +
                        "- 2 cups shredded mozzarella cheese\n" +
                        "- 1 onion, chopped\n" +
                        "- 2 cloves garlic, minced\n" +
                        "- Olive oil, salt, pepper, Italian herbs",

                "Instructions:\n" +
                        "1. In a skillet, heat olive oil and sauté onions and garlic. Add minced meat/veg and cook until browned.\n" +
                        "2. Stir in tomato sauce, herbs, salt, and pepper. Simmer for 15 minutes.\n" +
                        "3. Preheat oven to 180°C (356°F).\n" +
                        "4. In a baking dish, spread a layer of meat sauce, then a lasagna sheet, followed by béchamel sauce and cheese.\n" +
                        "5. Repeat layers, finishing with béchamel and cheese on top.\n" +
                        "6. Cover with foil and bake for 25 minutes. Remove foil and bake another 10 minutes until golden.\n" +
                        "7. Let rest 10 minutes before slicing and serving."
        ));

        recipeDetails.put("Caprese Salad", new RecipeDetail(
                "Ingredients:\n" +
                        "- 2 large ripe tomatoes, sliced\n" +
                        "- 200g fresh mozzarella, sliced\n" +
                        "- Fresh basil leaves\n" +
                        "- 2 tablespoons extra virgin olive oil\n" +
                        "- 1 tablespoon balsamic vinegar (optional)\n" +
                        "- Salt and freshly ground black pepper to taste",

                "Instructions:\n" +
                        "1. Arrange alternating slices of tomato and mozzarella on a serving platter.\n" +
                        "2. Tuck fresh basil leaves between the slices.\n" +
                        "3. Drizzle olive oil and optional balsamic vinegar over the top.\n" +
                        "4. Season with salt and pepper.\n" +
                        "5. Serve immediately as a refreshing appetizer or side."
        ));

        recipeDetails.put("Spaghetti Bolognese", new RecipeDetail(
                "Ingredients:\n" +
                        "- 300g spaghetti\n" +
                        "- 300g ground beef or plant-based mince\n" +
                        "- 1 onion, finely chopped\n" +
                        "- 2 cloves garlic, minced\n" +
                        "- 400g canned tomatoes or tomato paste\n" +
                        "- 1 tsp dried oregano\n" +
                        "- 1 tsp dried basil\n" +
                        "- Salt and pepper to taste\n" +
                        "- Parmesan cheese for serving\n" +
                        "- Olive oil",

                "Instructions:\n" +
                        "1. Boil spaghetti in salted water until al dente. Drain and set aside.\n" +
                        "2. Heat olive oil in a pan and sauté onion and garlic until soft.\n" +
                        "3. Add ground meat and cook until browned.\n" +
                        "4. Stir in tomato paste or canned tomatoes, oregano, basil, salt, and pepper.\n" +
                        "5. Simmer for 15–20 minutes.\n" +
                        "6. Toss the sauce with cooked spaghetti.\n" +
                        "7. Serve hot, topped with grated Parmesan."
        ));

        recipeDetails.put("Tacos", new RecipeDetail(
                "Ingredients:\n" +
                        "- 6 taco shells\n" +
                        "- 250g ground meat or black beans\n" +
                        "- 1/2 tsp chili powder\n" +
                        "- 1/2 tsp cumin\n" +
                        "- 1/2 tsp garlic powder\n" +
                        "- Salt to taste\n" +
                        "- 1 cup shredded lettuce\n" +
                        "- 1/2 cup salsa\n" +
                        "- 1/2 cup shredded cheese\n" +
                        "- Optional: sour cream, guacamole",

                "Instructions:\n" +
                        "1. Cook ground meat or beans in a skillet with spices and a splash of water.\n" +
                        "2. Simmer until meat is cooked through or beans are heated and coated in sauce.\n" +
                        "3. Warm taco shells in an oven or skillet.\n" +
                        "4. Fill each shell with meat/bean mixture, then top with lettuce, salsa, cheese, and other desired toppings.\n" +
                        "5. Serve immediately."
        ));

        recipeDetails.put("Quesadilla", new RecipeDetail(
                "Ingredients:\n" +
                        "- 2 large flour tortillas\n" +
                        "- 1 cup shredded cheese (cheddar, mozzarella, or mix)\n" +
                        "- 1/2 cup diced bell peppers\n" +
                        "- 1/4 cup sliced onions\n" +
                        "- 1 tsp taco seasoning\n" +
                        "- Butter or oil for greasing\n" +
                        "- Optional: cooked chicken, beans, corn",

                "Instructions:\n" +
                        "1. Heat a skillet over medium heat and grease lightly with butter or oil.\n" +
                        "2. Place one tortilla on the skillet. Sprinkle cheese evenly, followed by peppers, onions, seasoning, and any additional fillings.\n" +
                        "3. Top with the second tortilla and press gently.\n" +
                        "4. Cook until the bottom is golden, then carefully flip and cook the other side.\n" +
                        "5. Remove from skillet and slice into wedges. Serve with salsa, sour cream, or guacamole."
        ));

        recipeDetails.put("Burrito", new RecipeDetail(
                "Ingredients:\n" +
                        "- 2 large flour tortillas\n" +
                        "- 1 cup cooked rice\n" +
                        "- 1/2 cup cooked black beans\n" +
                        "- 1/2 cup grilled chicken or paneer\n" +
                        "- 1/4 cup shredded lettuce\n" +
                        "- 1/4 cup shredded cheese\n" +
                        "- 2 tbsp sour cream\n" +
                        "- 2 tbsp salsa\n" +
                        "- Optional: guacamole, hot sauce",

                "Instructions:\n" +
                        "1. Warm the tortillas slightly to make them pliable.\n" +
                        "2. Layer rice, beans, chicken/paneer, lettuce, cheese, and condiments in the center of each tortilla.\n" +
                        "3. Fold in the sides, then roll tightly from the bottom up to form a burrito.\n" +
                        "4. Optionally, grill the wrapped burrito on a skillet for a crispy exterior.\n" +
                        "5. Serve warm with extra salsa or dip."
        ));

        recipeDetails.put("Nachos", new RecipeDetail(
                "Ingredients:\n" +
                        "- 200g tortilla chips\n" +
                        "- 1 cup shredded cheese (cheddar or mix)\n" +
                        "- 1/2 cup cooked beans (black or refried)\n" +
                        "- 1/4 cup sliced jalapeños\n" +
                        "- 1/4 cup diced tomatoes\n" +
                        "- 2 tbsp sour cream\n" +
                        "- 2 tbsp salsa\n" +
                        "- Optional: guacamole, green onions",

                "Instructions:\n" +
                        "1. Preheat oven to 180°C (356°F).\n" +
                        "2. On a baking tray, spread a layer of tortilla chips.\n" +
                        "3. Sprinkle beans, cheese, jalapeños, and tomatoes evenly over the chips.\n" +
                        "4. Bake for 8–10 minutes or until cheese is melted.\n" +
                        "5. Remove from oven and top with sour cream, salsa, and other garnishes.\n" +
                        "6. Serve immediately."
        ));

        recipeDetails.put("Enchiladas", new RecipeDetail(
                "Ingredients:\n" +
                        "- 6 small corn tortillas\n" +
                        "- 2 cups cooked chicken or beans\n" +
                        "- 1 cup enchilada sauce\n" +
                        "- 1 cup shredded cheese\n" +
                        "- 1/2 onion, finely chopped\n" +
                        "- 1 tbsp oil\n" +
                        "- Optional: chopped cilantro for garnish",

                "Instructions:\n" +
                        "1. Preheat oven to 180°C (356°F).\n" +
                        "2. Heat oil in a pan and sauté onions until soft. Add cooked chicken or beans and a few tablespoons of enchilada sauce.\n" +
                        "3. Lightly warm tortillas to soften them.\n" +
                        "4. Fill each tortilla with the mixture, roll tightly, and place seam-side down in a baking dish.\n" +
                        "5. Pour remaining enchilada sauce over the rolls and top with cheese.\n" +
                        "6. Bake for 20 minutes or until cheese is bubbly. Garnish and serve."
        ));

        recipeDetails.put("Fried Rice", new RecipeDetail(
                "Ingredients:\n" +
                        "- 2 cups cooked rice (preferably cold)\n" +
                        "- 1 cup mixed vegetables (carrots, peas, bell peppers)\n" +
                        "- 2 tbsp oil\n" +
                        "- 2 cloves garlic, minced\n" +
                        "- 1-2 eggs, lightly beaten (optional)\n" +
                        "- 2 tbsp soy sauce\n" +
                        "- 1 tsp sesame oil\n" +
                        "- Salt and pepper to taste\n" +
                        "- Spring onions for garnish",

                "Instructions:\n" +
                        "1. Heat oil in a large wok or pan over medium-high heat.\n" +
                        "2. Add garlic and sauté for 30 seconds.\n" +
                        "3. If using, scramble the eggs and cook until just set. Push aside.\n" +
                        "4. Add vegetables and stir-fry until tender-crisp.\n" +
                        "5. Add cooked rice, soy sauce, and sesame oil. Stir well to combine.\n" +
                        "6. Season with salt and pepper. Garnish with chopped spring onions and serve hot."
        ));

        recipeDetails.put("Kung Pao Chicken", new RecipeDetail(
                "Ingredients:\n" +
                        "- 500g diced boneless chicken\n" +
                        "- 1/2 cup bell peppers (red and green), chopped\n" +
                        "- 1/4 cup roasted peanuts\n" +
                        "- 2 tbsp soy sauce\n" +
                        "- 1 tbsp vinegar\n" +
                        "- 1 tbsp chili garlic sauce\n" +
                        "- 1 tsp sugar\n" +
                        "- 2 cloves garlic, minced\n" +
                        "- 1 inch ginger, grated\n" +
                        "- 1 tbsp oil",

                "Instructions:\n" +
                        "1. In a bowl, mix soy sauce, vinegar, chili sauce, and sugar. Set aside.\n" +
                        "2. Heat oil in a wok and sauté garlic and ginger until fragrant.\n" +
                        "3. Add chicken and stir-fry until cooked through.\n" +
                        "4. Add bell peppers and cook for 2–3 minutes.\n" +
                        "5. Pour in the prepared sauce and mix well.\n" +
                        "6. Add peanuts, toss everything together, and cook for another minute.\n" +
                        "7. Serve hot with steamed rice."
        ));

        recipeDetails.put("Spring Rolls", new RecipeDetail(
                "Ingredients:\n" +
                        "- Spring roll wrappers\n" +
                        "- 1 cup stir-fried veggies (cabbage, carrots, bean sprouts)\n" +
                        "- 1 tsp soy sauce\n" +
                        "- 1 tsp vinegar\n" +
                        "- Salt and pepper\n" +
                        "- Cornstarch slurry (for sealing)\n" +
                        "- Oil for deep frying",

                "Instructions:\n" +
                        "1. Mix stir-fried veggies with soy sauce, vinegar, salt, and pepper. Cool the mixture.\n" +
                        "2. Place 1–2 tablespoons of filling on each wrapper. Fold and roll tightly.\n" +
                        "3. Seal edges with cornstarch slurry.\n" +
                        "4. Heat oil in a deep pan and fry rolls until golden and crisp.\n" +
                        "5. Drain on paper towels and serve with sweet chili sauce."
        ));

        recipeDetails.put("Chow Mein", new RecipeDetail(
                "Ingredients:\n" +
                        "- 200g noodles\n" +
                        "- 1 cup shredded vegetables (carrots, cabbage, bell peppers)\n" +
                        "- 2 tbsp soy sauce\n" +
                        "- 1 tbsp vinegar\n" +
                        "- 2 cloves garlic, minced\n" +
                        "- 1/2 tsp pepper\n" +
                        "- 2 tbsp oil\n" +
                        "- Spring onions for garnish",

                "Instructions:\n" +
                        "1. Boil noodles until al dente. Drain and toss with a little oil.\n" +
                        "2. Heat oil in a wok, sauté garlic, then add vegetables. Stir-fry briefly.\n" +
                        "3. Add noodles, soy sauce, vinegar, and pepper. Toss well to combine.\n" +
                        "4. Garnish with chopped spring onions and serve hot."
        ));

        recipeDetails.put("Sweet and Sour Pork", new RecipeDetail(
                "Ingredients:\n" +
                        "- 500g pork, cut into bite-sized pieces\n" +
                        "- 1/2 cup pineapple chunks\n" +
                        "- 1/2 cup chopped bell peppers\n" +
                        "- 2 tbsp sweet and sour sauce\n" +
                        "- 1 tbsp soy sauce\n" +
                        "- 1 tbsp vinegar\n" +
                        "- 1 tbsp sugar\n" +
                        "- 1/4 cup cornstarch\n" +
                        "- Oil for frying",

                "Instructions:\n" +
                        "1. Toss pork pieces in cornstarch and deep-fry until golden. Set aside.\n" +
                        "2. In a pan, heat a bit of oil and sauté bell peppers and pineapple.\n" +
                        "3. Add sauces, vinegar, and sugar. Simmer until slightly thick.\n" +
                        "4. Add pork and toss to coat evenly.\n" +
                        "5. Serve hot with rice."
        ));


        recipeDetails.put("Cheeseburger", new RecipeDetail(
                "Ingredients:\n" +
                        "- 2 burger buns\n" +
                        "- 2 beef patties\n" +
                        "- 2 cheese slices\n" +
                        "- Lettuce leaves\n" +
                        "- Tomato slices\n" +
                        "- Pickles (optional)\n" +
                        "- Ketchup, mustard, or burger sauce",

                "Instructions:\n" +
                        "1. Preheat grill or skillet over medium-high heat.\n" +
                        "2. Grill beef patties for about 3–4 minutes per side, until cooked to desired doneness.\n" +
                        "3. In the last minute of cooking, place a slice of cheese on each patty to melt.\n" +
                        "4. Lightly toast the burger buns.\n" +
                        "5. Assemble burgers with lettuce, tomato, cheese-topped patty, and sauces of choice.\n" +
                        "6. Serve hot with fries or salad."
        ));

        recipeDetails.put("Hot Dog", new RecipeDetail(
                "Ingredients:\n" +
                        "- 2 hot dog buns\n" +
                        "- 2 sausages (beef, chicken, or veg)\n" +
                        "- 2 tbsp mustard\n" +
                        "- 2 tbsp ketchup\n" +
                        "- 1/4 cup chopped onions\n" +
                        "- Optional: relish, cheese, jalapeños",

                "Instructions:\n" +
                        "1. Grill or pan-fry sausages until heated through and slightly charred.\n" +
                        "2. Warm or toast the buns.\n" +
                        "3. Place a sausage in each bun.\n" +
                        "4. Top with mustard, ketchup, onions, and optional toppings.\n" +
                        "5. Serve immediately."
        ));

        recipeDetails.put("Mac & Cheese", new RecipeDetail(
                "Ingredients:\n" +
                        "- 2 cups elbow macaroni\n" +
                        "- 2 tbsp butter\n" +
                        "- 2 tbsp all-purpose flour\n" +
                        "- 2 cups milk\n" +
                        "- 1.5 cups shredded cheese (cheddar or mix)\n" +
                        "- Salt and pepper to taste",

                "Instructions:\n" +
                        "1. Cook macaroni according to package directions. Drain and set aside.\n" +
                        "2. In a saucepan, melt butter over medium heat. Whisk in flour and cook for 1–2 minutes to form a roux.\n" +
                        "3. Gradually add milk, stirring constantly until sauce thickens.\n" +
                        "4. Add cheese, stir until melted. Season with salt and pepper.\n" +
                        "5. Mix in cooked macaroni. Serve hot or bake with extra cheese topping for 15 minutes at 180°C (356°F)."
        ));

        recipeDetails.put("BBQ Dish", new RecipeDetail(
                "Ingredients:\n" +
                        "- 500g boneless chicken or paneer\n" +
                        "- 1/2 cup BBQ sauce\n" +
                        "- 2 tbsp olive oil\n" +
                        "- 3 cloves garlic, minced\n" +
                        "- 1 tsp smoked paprika\n" +
                        "- 1/2 tsp chili flakes\n" +
                        "- Salt to taste",

                "Instructions:\n" +
                        "1. In a bowl, mix BBQ sauce, olive oil, garlic, paprika, chili flakes, and salt.\n" +
                        "2. Marinate chicken or paneer in the mixture for at least 30 minutes.\n" +
                        "3. Preheat grill or grill pan to high heat.\n" +
                        "4. Grill pieces until charred and cooked through, basting with extra BBQ sauce.\n" +
                        "5. Serve hot with grilled corn, salad, or rice."
        ));

        recipeDetails.put("Caesar Salad", new RecipeDetail(
                "Ingredients:\n" +
                        "- 1 head romaine lettuce, chopped\n" +
                        "- 1 cup croutons\n" +
                        "- 1/4 cup Caesar dressing\n" +
                        "- 1/4 cup shaved parmesan cheese\n" +
                        "- Optional: grilled chicken or bacon bits",

                "Instructions:\n" +
                        "1. In a large bowl, combine chopped lettuce and croutons.\n" +
                        "2. Add Caesar dressing and toss well to coat evenly.\n" +
                        "3. Top with shaved parmesan and optional protein.\n" +
                        "4. Serve chilled."
        ));

    }

    public static RecipeDetail getDetailsFor(String recipeName) {
        return recipeDetails.get(recipeName);
    }
}
