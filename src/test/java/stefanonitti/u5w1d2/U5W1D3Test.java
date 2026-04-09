package stefanonitti.u5w1d2;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import stefanonitti.u5w1d2.enums.StatoTavolo;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import stefanonitti.u5w1d2.entities.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class U5W1D3Test {



        @Autowired
        private ApplicationContext ctx;

        @Test
        void testCreazioneTavolo() {
            Tavolo tavolo = new Tavolo(5, 4, StatoTavolo.LIBERO);

            assertEquals(5, tavolo.getNumero());
            assertEquals(StatoTavolo.LIBERO, tavolo.getStato());
        }

        @Test
        void testCalcoloTotaleOrdineSenzaSpring() {
            Ordine ordine = new Ordine();
            ordine.setCostoCoperto(2.00);
            ordine.setNumeroCoperti(2);

            Pizza margherita = new Pizza("Margherita", 1000, 5.00);
            ordine.getElementiOrdinati().add(margherita);
            assertEquals(9.00, ordine.calcolaTotale());
        }

        @Test
        void testBeanMargheritaEsisteEdECorretto() {
            Pizza p = (Pizza) ctx.getBean("margherita");

            assertNotNull(p);
            assertEquals("Pizza Margherita", p.getName());
        }

        @ParameterizedTest
        @CsvSource({
                "1, 2.50",
                "2, 5.00",
                "4, 10.00",
                "10, 25.00"
        })
        void testCalcoloCostoCopertiParametrico(int numeroCopertiPassati, double costoAtteso) {
            Ordine ordine = new Ordine();
            ordine.setCostoCoperto(2.50);
            ordine.setNumeroCoperti(numeroCopertiPassati);

            assertEquals(costoAtteso, ordine.calcolaTotale());
        }

        @Test
        void testOrdineEPrototype() {
            Ordine ordine1 = ctx.getBean(Ordine.class);
            Ordine ordine2 = ctx.getBean(Ordine.class);

            assertNotSame(ordine1, ordine2);
        }
    }
