package stefanonitti.u5w1d2.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import stefanonitti.u5w1d2.entities.Drink;
import stefanonitti.u5w1d2.entities.Ingrediente;
import stefanonitti.u5w1d2.entities.Menu;
import stefanonitti.u5w1d2.entities.Pizza;

import java.util.Arrays;

@Configuration
public class AppConfig {
    @Bean
    public Ingrediente mozzarella() { return new Ingrediente("Mozzarella", 92, 0.69); }

    @Bean
    public Ingrediente prosciutto() { return new Ingrediente("Prosciutto", 35, 0.99); }

    @Bean
    public Ingrediente cipolle() { return new Ingrediente("Cipolle", 22, 0.69); }

    @Bean
    public Ingrediente ananas() { return new Ingrediente("Ananas", 24, 0.79); }

    @Bean
    public Ingrediente salame() { return new Ingrediente("Salame", 86, 0.99); }

    @Bean
    public Pizza margherita() {
        return new Pizza("Pizza Margherita", 1104, 4.99);
    }

    @Bean
    public Pizza hawaiianPizza() {
        Pizza p = new Pizza("Hawaiian Pizza", 1024, 6.49);
        p.setIngredienti(Arrays.asList(prosciutto(), ananas()));
        return p;
    }

    @Bean
    public Pizza salamePizza() {
        Pizza p = new Pizza("Salami Pizza", 1160, 5.99);
        p.setIngredienti(Arrays.asList(salame()));
        return p;
    }

    @Bean
    public Drink lemonade() { return new Drink("Lemonade (0.33l)", 128, 1.29); }

    @Bean
    public Drink water() { return new Drink("Water (0.5l)", 0, 1.29); }

    @Bean
    public Drink wine() { return new Drink("Wine (0.75l, 13%)", 607, 7.49); }

    @Bean
    public Menu menu() {
        return new Menu("Menù strettissimo",
                Arrays.asList(margherita(), hawaiianPizza(), salamePizza()),
                Arrays.asList(mozzarella(), prosciutto(), cipolle(), ananas(), salame()),
                Arrays.asList(lemonade(), water(), wine())
        );
    }
}
