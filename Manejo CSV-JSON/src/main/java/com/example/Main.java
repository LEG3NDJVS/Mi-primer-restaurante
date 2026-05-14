package com.example;

import com.example.controller.RestauranteController;

public class Main {
    public static void main(String[] args) {
        try {
            RestauranteController restauranteController = new RestauranteController();
            restauranteController.iniciar();
        } catch (Exception e) {
            // Esto imprimirá el error real (ej: "No se encuentra el archivo" o "Error en la línea 1")
            System.err.println("CAUSA DEL ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
