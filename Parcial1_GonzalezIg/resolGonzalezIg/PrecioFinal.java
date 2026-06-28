package resolGonzalezIg;

public interface PrecioFinal {
    double calcularPrecioFinal(String metodo, int cuotas, boolean garantiaExtendida) throws CuotasInvalidasException;
}
