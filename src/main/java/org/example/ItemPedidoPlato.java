package org.example;

public class ItemPedidoPlato {
    private Platos plato;
    private int cantidad;

    public ItemPedidoPlato(Platos plato, int cantidad){
        validadrCantidad(cantidad);
        this.plato = plato;
        this.cantidad = cantidad;
    }

    private void validadrCantidad(int cantidad) {
        if(cantidad<=0){
            throw new IllegalStateException("la cantidad no puede ser negativa o 0");
        }
    }

    public Platos getPlato(){
        return plato;
    }

    public int getCantidad(){
        return cantidad;
    }
}
