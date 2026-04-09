package stefanonitti.u5w1d2.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import stefanonitti.u5w1d2.entities.*;
import stefanonitti.u5w1d2.entities.Menu;
import stefanonitti.u5w1d2.enums.StatoTavolo;

@Component
public class MyRunner implements CommandLineRunner {

    private Menu menu;
    private ApplicationContext ctx;

    public MyRunner(Menu menu, ApplicationContext ctx) {
        this.menu = menu;
        this.ctx = ctx;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- AVVIO ORDINE PIZZERIA ---");

        menu.printMenu();

        Tavolo t1 = new Tavolo(1, 4, StatoTavolo.OCCUPATO);

        Ordine ordine = ctx.getBean(Ordine.class);
        ordine.setTavolo(t1);
        ordine.setNumeroOrdine(1);
        ordine.setNumeroCoperti(2);

        ordine.getElementiOrdinati().add((Pizza) ctx.getBean("margherita"));
        ordine.getElementiOrdinati().add((Drink) ctx.getBean("water"));

        System.out.println("\nDETTAGLI ORDINE:");
        System.out.println("Tavolo: " + ordine.getTavolo().getNumero());
        System.out.println("Totale: " + ordine.calcolaTotale() + "€");
    }
}