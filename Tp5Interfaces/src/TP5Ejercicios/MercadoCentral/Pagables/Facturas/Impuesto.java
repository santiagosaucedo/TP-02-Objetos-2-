package Pagables.Facturas;

import Agencia.Agencia;

public class Impuesto extends Factura{
    private double tasaDelServicio;
    public Impuesto(Agencia agencia, double tasaDelServicio ) {
        super(agencia);
        this.tasaDelServicio = tasaDelServicio;
    }
    @Override
    public double getPrecio() {
        return tasaDelServicio;
    }
}
