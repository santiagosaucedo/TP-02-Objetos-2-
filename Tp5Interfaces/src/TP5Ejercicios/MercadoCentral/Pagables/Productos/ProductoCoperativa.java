package Pagables.Productos;

public class ProductoCoperativa extends Producto {
    public ProductoCoperativa(int stock, double precio) {
        super(stock, precio);
    }
    @Override
    public double getPrecio(){
        return super.getPrecio()  - ( super.getPrecio() * 0.10);
    }
}
