package com.example.utils;

import com.example.model.Ingrediente;
import com.example.model.Plato;
import java.io.*;
import java.util.ArrayList;

public class ManejadorArchivo {

    public static ArrayList<Ingrediente> leerArchivoIngredientesCSV(String ruta) throws Exception {
        ArrayList<Ingrediente> ingredientes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            br.readLine(); // IMPORTANTE: Salta la fila de títulos
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                if (d.length >= 2) {
                    ingredientes.add(new Ingrediente(d[0].trim(), Integer.parseInt(d[1].trim()), d[2].trim()));
                }
            }
        }
        return ingredientes;
    }

    public static ArrayList<Plato> leerArchivoPlatosCSV(String ruta, ArrayList<Ingrediente> disponibles) throws Exception {
        ArrayList<Plato> platos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            br.readLine(); // IMPORTANTE: Salta la fila de títulos
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                String nombreP = d[0].trim();
                int numIng = Integer.parseInt(d[1].trim());

                ArrayList<Ingrediente> ingP = new ArrayList<>();
                ArrayList<Integer> cantP = new ArrayList<>();

                for (int i = 0; i < numIng; i++) {
                    String nIng = d[2 + (i * 2)].trim();
                    int cant = Integer.parseInt(d[3 + (i * 2)].trim());

                    for (Ingrediente ing : disponibles) {
                        if (ing.getNombre().equalsIgnoreCase(nIng)) {
                            ingP.add(ing);
                            cantP.add(cant);
                            break;
                        }
                    }
                }
                platos.add(new Plato(nombreP, ingP, cantP));
            }
        }
        return platos;
    }

    public static void escribirVentasCSV(ArrayList<Plato> platos, String ruta) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {
            pw.println("NOMBRE DEL PLATO,UNIDADES VENDIDAS,GANANCIA");
            for (Plato p : platos) {
                if (p.getVentas() > 0) {
                    pw.println(p.getNombre() + "," + p.getVentas() + "," + p.calcularGanancia());
                }
            }
        }
    }
}