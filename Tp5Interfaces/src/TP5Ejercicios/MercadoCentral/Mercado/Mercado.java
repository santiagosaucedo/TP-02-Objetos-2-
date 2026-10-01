package Mercado;

import Pagables.Productos.Producto;

import java.util.ArrayList;
import java.util.List;

public class Mercado {
    private List<Producto> inventario;

    public void agregarInventario(Producto producto){
        inventario.add(producto);
    }
    public void sacarInventario(Producto producto){inventario.remove(producto);}
    public Mercado(){
        this.inventario = new ArrayList<Producto>();
    }
    public int getInventarioDe(Producto productoBuscado){
        return this.inventario.stream()
                              .filter(producto -> producto.equals(productoBuscado))
                              .findFirst()
                              .map(Producto::getStock)
                              .orElse(0);
    }
}
