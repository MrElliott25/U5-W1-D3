package stefanonitti.u5w1d2.entities;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import stefanonitti.u5w1d2.enums.StatoOrdine;

@Component
@Scope("prototype")
@Getter
@Setter
public class Ordine {

    private int numeroOrdine;
    private StatoOrdine stato;
    private int numeroCoperti;
    private LocalTime oraAcquisizione;
    private Tavolo tavolo;

    private List<MenuComponent> elementiOrdinati = new ArrayList<>();

    @Value("${costo.coperto}")
    private double costoCoperto;

    public Ordine() {
        this.oraAcquisizione = LocalTime.now();
        this.stato = StatoOrdine.IN_CORSO;
    }

    public double calcolaTotale() {
        double totale = 0;
        // Somma i prezzi di tutti gli elementi
        for (MenuComponent item : elementiOrdinati) {
            totale += item.getPrice();
        }
        // Aggiunge il costo dei coperti
        totale += (costoCoperto * numeroCoperti);

        return totale;
    }
}