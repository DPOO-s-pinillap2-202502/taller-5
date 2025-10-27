package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest {

    private Pedido ped;
    private ProductoMenu produCor;
    private ProductoMenu produPaMe;

    @BeforeEach
    public void setUp() {
        this.ped = new Pedido("satypi", "calle nep");
        this.produCor  = new ProductoMenu("corral", 14000);
        this.produPaMe = new ProductoMenu("papas medianas", 5500);
    }

    @Test
    public void totalConIva() {
        this.ped.agregarProducto(produCor);
        this.ped.agregarProducto(produPaMe);

        int totalEsperado = 23205;
        assertEquals(totalEsperado, this.ped.getPrecioTotalPedido());
        assertEquals("satypi", this.ped.getNombreCliente());
    }
}

