package Pagables.Facturas;

import Agencia.Agencia;
import Pagables.Pagable;

public abstract class Factura implements Pagable {

    private Agencia agencia;

    public Factura(Agencia agencia) {
        this.agencia = agencia;
    }

    public void registrarPago() {
        agencia.registrarPago(this);
    }

    public abstract double getPrecio();
}
