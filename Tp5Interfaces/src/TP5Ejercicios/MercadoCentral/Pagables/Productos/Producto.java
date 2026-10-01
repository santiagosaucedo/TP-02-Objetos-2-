package Pagables.Productos;

import Pagables.Pagable;

public class Producto implements Pagable {
    private int stock;
    private double precio;

    public Producto(int stock, double precio){
        this.stock = stock;
        this.precio = precio;
    }

    public void registrarPago() {
        this.stock -= 1;
    }
    public  int getStock(){
        return this.stock;
    }
    public double getPrecio(){
        return this.precio;
    }
}
