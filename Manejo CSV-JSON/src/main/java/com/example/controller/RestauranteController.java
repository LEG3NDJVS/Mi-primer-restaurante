package com.example.controller;

import com.example.utils.ManejadorArchivo;
import com.example.model.Restaurante;
import java.util.Scanner;

public class RestauranteController {

    private Restaurante restauranteCSV;

    public void iniciar() throws Exception {
        restauranteCSV = new Restaurante();
        Scanner sc = new Scanner(System.in);

        // Nombre directo
        restauranteCSV.setNombre("Mi primer corrientazo");

        System.out.println("========================================");
        System.out.println("Restaurante: " + restauranteCSV.getNombre());
        System.out.println("========================================");

        try {
            // USANDO TUS RUTAS ABSOLUTAS
            String rutaIng = "C:\\Users\\juanc\\Downloads\\Manejo CSV-JSON - Archivos con clases\\Manejo CSV-JSON\\src\\main\\resources\\ingredientes.csv";
            String rutaPla = "C:\\Users\\juanc\\Downloads\\Manejo CSV-JSON - Archivos con clases\\Manejo CSV-JSON\\src\\main\\resources\\platos.csv";

            restauranteCSV.setIngredientes(ManejadorArchivo.leerArchivoIngredientesCSV(rutaIng));
            restauranteCSV.setPlatos(ManejadorArchivo.leerArchivoPlatosCSV(rutaPla, restauranteCSV.getIngredientes()));

        } catch (Exception e) {
            // Esto te dirá exactamente qué falló (si la ruta está mal o el formato)
            throw new Exception("Error al cargar datos: " + e.getMessage());
        }

        int opcion = 0;
        while (opcion != -1) {
            System.out.println("\n--- MENÚ DISPONIBLE ---");
            int i = 0;
            for (i = 0; i < restauranteCSV.getPlatos().size(); i++) {
                System.out.println((i + 1) + ". " + restauranteCSV.getPlatos().get(i).getNombre() +
                        " [Precio: $" + restauranteCSV.getPlatos().get(i).getPrecio() + "]");
            }
            System.out.println((i + 1) + ". Generar Reporte y Salir");
            System.out.print("\nSelección: ");

            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                if (opcion > 0 && opcion <= restauranteCSV.getPlatos().size()) {
                    System.out.print("Cantidad vendida: ");
                    int unidades = sc.nextInt();
                    restauranteCSV.registrarVenta(restauranteCSV.getPlatos().get(opcion - 1).getNombre(), unidades);
                    System.out.println("Venta registrada.");
                } else if (opcion == restauranteCSV.getPlatos().size() + 1) {
                    opcion = -1;
                }
            } else {
                sc.next();
            }
        }

        try {
            String rutaRep = "C:\\Users\\juanc\\Downloads\\Manejo CSV-JSON - Archivos con clases\\Manejo CSV-JSON\\src\\main\\resources\\reporte_ventas.csv";
            ManejadorArchivo.escribirVentasCSV(restauranteCSV.getPlatos(), rutaRep);
            System.out.println("\nReporte generado en: " + rutaRep);
        } catch (Exception e) {
            System.out.println("Error al guardar reporte: " + e.getMessage());
        }
    }
}
