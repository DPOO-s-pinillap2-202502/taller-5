package uniandes.dpoo.hamburguesas.tests;

import static org.junit.Assert.assertTrue;       
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest {

    private ProductoMenu produCor;
    private ProductoMenu produPaMe;
    private ProductoMenu produGa;
    private ArrayList<ProductoMenu> producCombo;

    @BeforeEach
    public void setUp() {
        this.produCor = new ProductoMenu("corral", 14000);
        this.produPaMe = new ProductoMenu("papas medianas", 5500);
        this.produGa = new ProductoMenu("gaseosa", 5000);

        this.producCombo = new ArrayList<>();
        this.producCombo.add(produCor);
        this.producCombo.add(produPaMe);
        this.producCombo.add(produGa);
    }

    @Test
    public void precioDescuento() {
        Combo comboCorral = new Combo("combo corral", 0.10, producCombo);

        int precioEsperado = (int) ((14000 + 5500 + 5000) * 0.10);
        assertEquals(precioEsperado, comboCorral.getPrecio());
        assertEquals("combo corral", comboCorral.getNombre());

        String textoFactura = comboCorral.generarTextoFactura();
        assertTrue(textoFactura.contains("Combo combo corral"));
        assertTrue(textoFactura.contains("0.1"));
        assertTrue(textoFactura.contains(String.valueOf(precioEsperado)));
    }
}

