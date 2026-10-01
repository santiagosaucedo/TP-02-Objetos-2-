import Agencia.Agencia;
import Caja.Caja;
import Mercado.Mercado;
import Pagables.Facturas.Factura;
import Pagables.Facturas.Impuesto;
import Pagables.Facturas.servicio;
import Pagables.Pagable;
import Pagables.Productos.Producto;
import Pagables.Productos.ProductoCoperativa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MercadoTest {
    private Mercado mercadoTest;
    private Caja cajaTest;
    private ProductoCoperativa javonDeCoperativa;
    private Producto cereal;
    private Agencia agenciaTest;
    private servicio servicioDeLuz;
    private Impuesto impuestoJueguito;



    @BeforeEach
    public void setUp() {
        mercadoTest = new Mercado();
        cajaTest = new Caja();
        cereal = new Producto(32 , 12 );
        javonDeCoperativa = new ProductoCoperativa(32 , 12);


        agenciaTest = new Agencia() {
            @Override
            public void registrarPago(Factura factura) {}
        };

        servicioDeLuz = new servicio(agenciaTest, 2 , 24 );
        impuestoJueguito = new Impuesto(agenciaTest,90);
    }

    @Test
    public void testPagandoFacturasYProductos(){
        cajaTest.agregarPagable(cereal);
        cajaTest.agregarPagable(servicioDeLuz);
        cajaTest.agregarPagable(impuestoJueguito);
        assertEquals(150,cajaTest.montoTotal());
    }


    @Test
    public void testPrecioTotalSinDescuento(){
        cajaTest.agregarPagable(cereal);
        cajaTest.agregarPagable(cereal);
        assertEquals(24,cajaTest.montoTotal());
    }
    @Test
    public void testPrecioTotalConTodo(){
        cajaTest.agregarPagable(cereal);
        cajaTest.agregarPagable(cereal);
        cajaTest.agregarPagable(javonDeCoperativa);
        assertEquals(34.8,cajaTest.montoTotal());
    }

    @Test
    public void testBajaElStock(){
        cajaTest.agregarPagable(cereal);
        cajaTest.agregarPagable(cereal);
        cajaTest.agregarPagable(javonDeCoperativa);
        mercadoTest.agregarInventario(cereal);
        mercadoTest.agregarInventario(javonDeCoperativa);
        assertEquals(30,mercadoTest.getInventarioDe(cereal));
        assertEquals(31,mercadoTest.getInventarioDe(javonDeCoperativa));
    }


}
