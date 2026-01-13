import java.util.ArrayList;

public class Meal {
    private String name;
    private double price;
    private ArrayList<String> ingredients;
    private String recipe;

    public Meal(double price, ArrayList<String> ingredients, String recipe, String name) {
        this.price = price;
        this.ingredients = ingredients;
        this.recipe = recipe;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ArrayList<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(ArrayList<String> ingredients) {
        this.ingredients = ingredients;
    }

    public String getRecipe() {
        return recipe;
    }

    public void setRecipe(String recipe) {
        this.recipe = recipe;
    }
}
