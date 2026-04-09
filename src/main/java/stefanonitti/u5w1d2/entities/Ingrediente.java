package stefanonitti.u5w1d2.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Ingrediente extends MenuComponent{
    public Ingrediente(String nome, int calories, double price){
        super(nome, calories, price);
    }
}
