package Caja;

import Pagables.Pagable;

import java.util.ArrayList;
import java.util.List;

public class Caja {
    private List<Pagable> productosAPagar;

    public double montoTotal(){
        return productosAPagar.stream().mapToDouble(Pagable::getPrecio).sum();
    }

    public void agregarPagable(Pagable cosaAPagar){
        this.productosAPagar.add(cosaAPagar);
        cosaAPagar.registrarPago();
    }


    public Caja(){
        this.productosAPagar = new ArrayList<>();
    }
}
