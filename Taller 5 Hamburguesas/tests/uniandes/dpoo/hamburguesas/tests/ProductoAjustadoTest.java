package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest {

    private ProductoMenu produCor;
    private ProductoAjustado produAjus;

    @BeforeEach
    public void setUp() {
        this.produCor  = new ProductoMenu("corral", 14000);
        this.produAjus = new ProductoAjustado(produCor);
    }

    @Test
    public void nombreYPrecio() {
        assertEquals("corral", produAjus.getNombre());
        assertEquals(0, produAjus.getPrecio()); 
    }
}
