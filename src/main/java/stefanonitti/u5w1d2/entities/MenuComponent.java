package stefanonitti.u5w1d2.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class MenuComponent {
    protected String name;
    protected int calories;
    protected double price;
}