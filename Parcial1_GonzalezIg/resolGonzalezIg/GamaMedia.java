package resolGonzalezIg;

import java.time.LocalDate;

public class GamaMedia extends Celular {
    public static final double RECARGO = 0.12;

    public GamaMedia(String nombre, double precioBase, int garantia, LocalDate fechaLanzamiento) {
        super (nombre, precioBase, garantia, RECARGO, fechaLanzamiento); 
    }
}
