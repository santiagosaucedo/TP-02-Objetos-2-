import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;

public class PersonasYMascotasTest {
    private Persona Santiago;
    private Persona Aime;
    private Mascota Negro;
    private Mascota Hades;
    Collection<Nombrable> listaMezclada = new ArrayList<>();

    @BeforeEach
    public void setUp() {
        Santiago = new Persona("Santiago", 23,2003);
        Aime = new Persona("Aime", 19,2006);
        Hades = new Mascota("Hades","GatoPeludoGrisYBlanco");
        Negro = new Mascota("Negro","GatoNegro");

        listaMezclada.add(Santiago);
        listaMezclada.add(Aime);
        listaMezclada.add(Hades);
        listaMezclada.add(Negro);


    }

    @Test
    public void testImprimirNombres() {
        for (Nombrable elemento : listaMezclada) {
            System.out.println(elemento.getNombre());
        }
    }
}
