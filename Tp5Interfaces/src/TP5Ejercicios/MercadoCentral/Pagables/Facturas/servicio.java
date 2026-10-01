package Pagables.Facturas;

import Agencia.Agencia;

public class servicio extends Factura{
    private int cantidadUnidadesConsumidas;
    private double costoPorUnidad;

    public servicio(Agencia agencia , int cantidadesConsumidas ,double costoPorCantidad){
        super(agencia);
        this.cantidadUnidadesConsumidas = cantidadesConsumidas;
        this.costoPorUnidad = costoPorCantidad;
    }
    @Override
    public double getPrecio() {
        return costoPorUnidad *  cantidadUnidadesConsumidas;
    }

}
