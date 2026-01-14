import java.util.ArrayList;

public class VeggieMeal extends Meal{

    private boolean meatSubstitute;

    public VeggieMeal(double price, ArrayList<String> ingredients, String recipe, String name, boolean meatSubstitute) {
        super(price, ingredients, recipe, name);
        this.meatSubstitute = meatSubstitute;
    }

    public boolean isMeatSubstitute() {
        return meatSubstitute;
    }

    public void setMeatSubstitute(boolean meatSubstitute) {
        this.meatSubstitute = meatSubstitute;
    }

   @Override
    public void setPrice( double price ){
        price *=2;
        super.setPrice(price);
    }
}
