package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RestauranteTest {
    @Test
    void calculoConVisa() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, Pago.VISA, 0.02);

        /*coca = 2*100 = 200
        pizza = 200
        visa = total - (precioBebidas * 0.03)
        propina = (visa) * 0.02
        total = visa + propina = 394.0 + 7.88 = 401.88
        */

        double total = pago.calcularTotal();
        assertEquals(401.88, total);
    }

    @Test
    void calculoConMastercard() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, Pago.MASTERCARD, 0.03);

        /*coca = 2*100 = 200
        pizza = 200
        Mastercard = total - (precioPlato * 0.02)
        propina = (Mastercard) * 0.03
        total = Mastercard + propina = 396.0 + 11.88 = 407.88
        */

        double total = pago.calcularTotal();
        assertEquals(407.88, total);
    }

    @Test
    void calculoConComarcaPlus() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, Pago.COMARCA_PLUS, 0.05);

        /*coca = 2*100 = 200
        pizza = 200
        ComarcaPlus = total - ((precioBebidas + precioPlato) * 0.02)
        propina = (ComarcaPlus) * 0.05
        total = ComarcaPlus + propina = 392.0 + 19.6 = 411.6
        */

        double total = pago.calcularTotal();
        assertEquals(411.6, total);
    }

    @Test

    void calculoConOtro() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, Pago.OTRA, 0.02);

        /*coca = 2*100 = 200
        pizza = 200
        propina = total * 0.02
        total = (precioBebidas + precioPlato) + propina = 400 + 8 = 408.0
        */

        double total = pago.calcularTotal();
        assertEquals(408.0, total);
    }

    @Test
    void comprobarPrecioPlatos() {
        assertThrows(IllegalStateException.class, () -> {
            new Platos("Pizza", 0);
        });
    }

    @Test
    void comprobarPrecioBebidas() {
        assertThrows(IllegalStateException.class, () -> {
            new Bebidas("Coca", -123);
        });
    }

    @Test
    void comprobarCantidadBebidas() {
        Bebidas bebidaP = new Bebidas("Coca", 12);
        assertThrows(IllegalStateException.class, () -> {
            new ItemPedidoBebida(bebidaP, 0);
        });
    }

    @Test
    void comprobarCantidadPlatos() {
        Platos platoP = new Platos("Pizza", 23);
        assertThrows(IllegalStateException.class, () -> {
            new ItemPedidoPlato(platoP, -1);
        });
    }

    @Test
    void comprobarPropinaPago() {
        Pedido pedido = new Pedido();
        pedido.confirmarPedido();

        assertThrows(IllegalArgumentException.class, () -> {
            new Pago(pedido, Pago.VISA, 0.0);
        });
    }

    @Test
    void agregarBebidaPedido(){
        Bebidas bebidaP = new Bebidas("coca", 23);
        Pedido pedido = new Pedido();
        //se comprobara el espacio inicial con el espacio despues de intentar agregar la bebida
        int inicio = pedido.getBebidas().size();
        pedido.agregarBebida(bebidaP,1);
        assertEquals(inicio+1, pedido.getBebidas().size());
    }

    @Test
    void agregarPlatoPedido(){
        Platos platoP= new Platos("Pastel", 23);
        Pedido pedido = new Pedido();
        //se comprobara el espacio inicial con el espacio despues de intentar agregar el plato
        int inicio = pedido.getPlatos().size();
        pedido.agregarPlato(platoP,1);
        assertEquals(inicio+1, pedido.getPlatos().size());
    }

}
