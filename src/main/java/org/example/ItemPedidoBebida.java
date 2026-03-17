package org.example;

public class ItemPedidoBebida {
    private Bebidas bebida;
    private int cantidad;

    public ItemPedidoBebida(Bebidas bebida, int cantidad){
        validadrCantidad(cantidad);
        this.bebida = bebida;
        this.cantidad = cantidad;
    }

    private void validadrCantidad(int cantidad) {
        if(cantidad<=0){
            throw new IllegalStateException("la cantidad no puede ser negativa o 0");
        }
    }

    public Bebidas getBebida(){
        return bebida;
    }

    public int getCantidad(){

        return cantidad;
    }
}
