package com.example.model;
import java.util.ArrayList;

public class Restaurante {
    private String nombre;
    private ArrayList<Ingrediente> ingredientes = new ArrayList<>();
    private ArrayList<Plato> platos = new ArrayList<>();

    public void registrarVenta(String nombrePlato, int cantidad) {
        for (Plato p : platos) {
            if (p.getNombre().equalsIgnoreCase(nombrePlato)) {
                p.aumentarVenta(cantidad);
                System.out.println("Venta registrada exitosamente.");
                return;
            }
        }
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ArrayList<Ingrediente> getIngredientes() { return ingredientes; }
    public void setIngredientes(ArrayList<Ingrediente> ingredientes) { this.ingredientes = ingredientes; }
    public ArrayList<Plato> getPlatos() { return platos; }
    public void setPlatos(ArrayList<Plato> platos) { this.platos = platos; }
}