package resolGonzalezIg;

import java.time.LocalDate;

public abstract class Celular implements Cotizable, PrecioFinal {
    private String nombre;
    private double precioBase;
    private int garantia; // meses
    private double porcExt; // fracción, ej. 0.20 para 20%
    private LocalDate fechaLanzamiento;

    public Celular(String nombre, double precioBase, int garantia, double porcExt, LocalDate fechaLanzamiento) {
        if (precioBase < 0) throw new IllegalArgumentException("precioBase no puede ser negativo");
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.garantia = garantia;
        this.porcExt = porcExt;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase < 0) throw new IllegalArgumentException("precioBase no puede ser negativo");
        this.precioBase = precioBase;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    public double getPorcExt() {
        return porcExt;
    }

    protected void setPorcExt(double porcExt) {
        this.porcExt = porcExt;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public double calcularPrecioFinal() {
        return Math.round(precioBase * (1 + porcExt) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("%s (base=%.2f, garantia=%d meses, lanz=%s, recargo=%.2f%%)", 
                nombre, precioBase, garantia, fechaLanzamiento, porcExt * 100);
    }
    
    @Override
    public double calcularPrecioFinal (String metodo,int cuotas, boolean garantiaExtendida) throws CuotasInvalidasException {       
        if (metodo == null) metodo = "efectivo";

        double subtotal = precioBase;
        if (garantiaExtendida) {
            subtotal = subtotal * (1 + porcExt);
        }

        String m = metodo.trim().toLowerCase();

        double resultado;
        if (m.equals("efectivo") || m.equals("contado")) {
            // 30% de descuento
            if (cuotas != 1) {
            }
            resultado = subtotal * (1 - 0.30);
        } else if (m.equals("cuotas") || m.equals("tarjeta")) {
            // validar rango 1 a 12
            if (cuotas < 1 || cuotas > 12) {
                throw new CuotasInvalidasException("Cuotas inválidas: " + cuotas + " (debe estar entre 1 y 12)");
            }
            // 10% recargo por cuota
            resultado = subtotal * (1 + 0.10 * cuotas);
        } else {
            throw new IllegalArgumentException("Método de pago desconocido: " + metodo);
        }

        return Math.round(resultado * 100.0) / 100.0;
    }
}