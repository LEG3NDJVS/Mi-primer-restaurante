package com.example.model;
import java.util.ArrayList;

public class Plato {
    private String nombre;
    private ArrayList<Ingrediente> ingredientes;
    private ArrayList<Integer> cantidades;
    private int precio = 0;
    private int ventas = 0;

    public Plato(String nombre, ArrayList<Ingrediente> ingredientes, ArrayList<Integer> cantidades) {
        this.nombre = nombre;
        this.ingredientes = ingredientes;
        this.cantidades = cantidades;
        calcularPrecio();
    }

    private void calcularPrecio() {
        int costoReal = 0;
        for (int i = 0; i < ingredientes.size(); i++) {
            // Costo = Precio ingrediente * cantidad usada
            costoReal += ingredientes.get(i).getPrecio() * cantidades.get(i);
        }
        this.precio = costoReal * 2; // Multiplicar por 2 según administración
    }

    public int calcularGanancia() {
        // (Unidades vendidas * costo) / 2. El costo es precio / 2.
        int costoUnitario = this.precio / 2;
        return (this.ventas * costoUnitario) / 2;
    }

    public void aumentarVenta(int cantidad) { this.ventas += cantidad; }
    public String getNombre() { return nombre; }
    public int getVentas() { return ventas; }
    public int getPrecio() { return precio; }

    // Getters y Setters necesarios
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setIngredientes(ArrayList<Ingrediente> ingredientes) { this.ingredientes = ingredientes; }
    public void setCantidades(ArrayList<Integer> cantidades) { this.cantidades = cantidades; }
}