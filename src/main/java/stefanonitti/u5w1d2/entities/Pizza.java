package stefanonitti.u5w1d2.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Pizza extends MenuComponent{
    private List<Ingrediente> ingredienti;

    public Pizza(String nome, int calories, double price){
        super(nome, calories, price);
        this.ingredienti = new ArrayList<>();
    }

    public String getIngredients() {
        String res = "pomodoro, mozzarella";

        for (Ingrediente i : ingredienti) {
            res = res + ", " + i.getName().toLowerCase();
        }
        return res;
    }
}
