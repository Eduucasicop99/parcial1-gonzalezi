package resolGonzalezIg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Catalogo {
    private final List<Celular> items = new ArrayList<>();

    public void agregar(Celular c) {
        items.add(c);
    }

    public Optional<Celular> buscar(String nombre) {
        return items.stream().filter(i -> i.getNombre().equalsIgnoreCase(nombre)).findFirst();
    }

    public List<Celular> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double cotizar(String nombre) throws InvalidCelularException {
        Celular c = buscar(nombre).orElseThrow(() -> new InvalidCelularException("Celular no encontrado: " + nombre));
        return c.calcularPrecioFinal(); 
    }

    public double cotizar(String nombre, String metodo, int cuotas, boolean garantiaExtendida) throws InvalidCelularException, CuotasInvalidasException {
        Celular c = buscar(nombre).orElseThrow(() -> new InvalidCelularException("Celular no encontrado: " + nombre));
        return c.calcularPrecioFinal(metodo, cuotas, garantiaExtendida);
    }
}
