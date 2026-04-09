package stefanonitti.u5w1d2.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import stefanonitti.u5w1d2.enums.StatoTavolo;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tavolo {
    private int numero;
    private int copertiMassimi;
    private StatoTavolo stato;
}