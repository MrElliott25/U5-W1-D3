package stefanonitti.u5w1d2.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Menu {
    private String title;
    private List<Pizza> pizze;
    private List<Ingrediente> ingredienti;
    private List<Drink> drinks;

    public void printMenu() {
        System.out.println("----- " + title + " -----");

        System.out.println();
        System.out.println("PIZZE (Ingredienti) | Calorie | Prezzo");
        for (Pizza p : pizze) {
            System.out.println(p.getName() + " (" + p.getIngredients() + ") - " + p.getCalories() + " cal - " + p.getPrice() + "€");
        }

        System.out.println();
        System.out.println("INGREDIENTI\t |\t Calorie\t | \tPrezzo");
        for (Ingrediente i : ingredienti) {
            System.out.println(i.getName() + "\t\t" + i.getCalories() + "\t\t" + i.getPrice());
        }

        System.out.println();
        System.out.println("DRINKS | Calorie | Prezzo");
        for (Drink d : drinks) {
            System.out.println(d.getName() + "\t\t" + d.getCalories() + "\t\t" + d.getPrice());
        }
    }
}
