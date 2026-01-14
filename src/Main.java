import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        ArrayList<String> ingredients = new ArrayList<>();

        ingredients.add("Kartoffeln");
        ingredients.add("Wurst");

        Meal meal = new Meal(4.50, ingredients,
                "Alles mischen und kochen", "Wurstsuppe");

        //Aufgabe 5
        ArrayList<String> ingredients2 = new ArrayList<>();
        ingredients2.add("Kartoffeln");
        ingredients2.add("Wasser");

        VeggieMeal veggieMeal = new VeggieMeal(4, ingredients2,
                "Alles mischen und kochen", "Kartoffelsuppe", false );

        System.out.println(veggieMeal.getPrice()); //4

        veggieMeal.setPrice(4);
        System.out.println(veggieMeal.getPrice()); //8

        //Aufgabe 6
        ArrayList<Meal> mealList = new ArrayList<>();
        mealList.add(meal);
        mealList.add(veggieMeal);

        for( Meal m : mealList ){
            System.out.println( m.getName() );
        }




    }
}