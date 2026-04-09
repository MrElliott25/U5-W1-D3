package stefanonitti.u5w1d2.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Drink extends MenuComponent{
    public Drink(String nome, int calories, double price){
        super(nome, calories, price);
    }
}
