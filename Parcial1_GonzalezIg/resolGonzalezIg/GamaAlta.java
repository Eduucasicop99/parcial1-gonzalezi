package resolGonzalezIg;

import java.time.LocalDate;

public class GamaAlta extends Celular {
    public static final double RECARGO = 0.20;

    public GamaAlta(String nombre, double precioBase, int garantia, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, garantia, RECARGO, fechaLanzamiento);
    }
}
