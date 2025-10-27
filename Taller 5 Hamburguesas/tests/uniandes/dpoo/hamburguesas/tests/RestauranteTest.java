package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Restaurante;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;

public class RestauranteTest {

    @Test
    public void dosPedidos() throws Exception {
        Restaurante r = new Restaurante();
        r.iniciarPedido("A", "Dir A");
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> r.iniciarPedido("B", "Dir B"));
    }

    @Test
    public void sinPedido() {
        Restaurante r = new Restaurante();
        assertThrows(NoHayPedidoEnCursoException.class, r::cerrarYGuardarPedido);
    }
}

