package ui;

import model.*;
import data.GestorServicios;

public class main {

    public static void main(String[] args) {

        GestorServicios gestor = new GestorServicios();

        // Rutas gastronómicas
        RutaGastronomica ruta1 = new RutaGastronomica(3, "Sabores del Desierto", 4);
        RutaGastronomica ruta2 = new RutaGastronomica(4, "Ruta Andina Atacameña", 5);

        // Paseos
        PaseoLacustre paseo1 = new PaseoLacustre("Jeep 4x4", "Lagunas Altiplánicas", 6);
        PaseoLacustre paseo2 = new PaseoLacustre("Van turística", "Salar de Atacama", 3);

        // Excursiones
        ExcursionCultural exc1 = new ExcursionCultural("Valle de la Luna", "Atardecer en el Valle", 3);
        ExcursionCultural exc2 = new ExcursionCultural("Géiseres del Tatio", "Amanecer en el Altiplano", 5);

        // Agregar al gestor
        gestor.agregarServicio(ruta1);
        gestor.agregarServicio(ruta2);
        gestor.agregarServicio(paseo1);
        gestor.agregarServicio(paseo2);
        gestor.agregarServicio(exc1);
        gestor.agregarServicio(exc2);

        // Mostrar todo
        System.out.println("--- SERVICIOS SAN PEDRO DE ATACAMA ---");
        gestor.mostrarServicios();
    }
}
