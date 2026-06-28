package resolGonzalezIg;

import java.time.LocalDate;

public class GamaBaja extends Celular {
    public static final double RECARGO = 0.06;

    public GamaBaja(String nombre, double precioBase, int garantia, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, garantia, RECARGO, fechaLanzamiento);
    }
}
