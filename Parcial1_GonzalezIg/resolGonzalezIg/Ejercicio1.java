package resolGonzalezIg;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Ejercicio1 {
    public static void ejecutar() {
        Catalogo catalogo = new Catalogo();

        try {
            catalogo.agregar(new GamaAlta("Iphone 17 pro", 15000000.00, 24, LocalDate.parse("2024-03-10")));
            catalogo.agregar(new GamaMedia("Xiamoi Redmi Note 12", 710000.00, 18, LocalDate.parse("2023-07-01")));
            catalogo.agregar(new GamaBaja("Motorola G42", 250000.00, 12, LocalDate.parse("2022-11-15")));
        } catch (DateTimeParseException | IllegalArgumentException ex) {
            System.out.println("Error al crear celulares: " + ex.getMessage());
            return;
        }

        System.out.println("--- Catálogo: ---");
        for (Celular c : catalogo.getItems()) {
            System.out.printf("%s -> Precio final: %.2f%n", c.toString(), c.calcularPrecioFinal());
        }

        System.out.println();
        System.out.println("--- Cotizaciones individuales: ---");
        try {
            System.out.printf("Cotización Iphone 17 pro (efectivo, sin garantía extendida): %.2f%n", catalogo.cotizar("Iphone 17 pro","efectivo",1,false));
            System.out.printf("Cotización Xiamoi Redmi Note 12 (efectivo, con garantía extendida): %.2f%n", catalogo.cotizar("Xiamoi Redmi Note 12","efectivo",1,true));
            System.out.printf("Cotización Motorola G42 (6 cuotas): %.2f%n", catalogo.cotizar("Motorola G42","cuotas",6,false));

            System.out.print("Cotización Motorola G42 (20 cuotas, debe lanzar excepción): ");
            System.out.printf("%.2f%n", catalogo.cotizar("Motorola G42","cuotas",20,false));
        } catch (InvalidCelularException | CuotasInvalidasException ex) {
            System.out.println("Error en cotización: " + ex.getMessage());
        }
    }
}
