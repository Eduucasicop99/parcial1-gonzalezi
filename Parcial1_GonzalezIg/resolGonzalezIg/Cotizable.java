package resolGonzalezIg;

public interface Cotizable {
    double calcularPrecioFinal();
    double calcularPrecioFinal(String metodo, int cuotas, boolean garantiaExtendida) throws CuotasInvalidasException;
}