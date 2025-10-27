package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Producto;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {

    private Producto produCor;

    @BeforeEach
    public void setUp() {
        this.produCor = new ProductoMenu("corral", 14000);
    }

    @Test
    public void nombreYPrecio() {
        assertEquals("corral", produCor.getNombre());
        assertEquals(14000,  produCor.getPrecio());
    }
}
