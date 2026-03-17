package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<ItemPedidoBebida> bebidas;
    private List<ItemPedidoPlato> platos;
    private boolean confirmar;

    public Pedido(){
        bebidas = new ArrayList<>();
        platos = new ArrayList<>();
        confirmar = false;
    }
    public void agregarBebida(Bebidas b, int cantidad){
        if(confirmar==false){
            bebidas.add(new ItemPedidoBebida(b, cantidad));
        }
        else{
            throw new IllegalStateException("no se puede agregar bebidas a un pedido confirmado");
        }
    }

    public void agregarPlato(Platos p, int cantidad){
        if(confirmar==false) {
            platos.add(new ItemPedidoPlato(p, cantidad));
        }
        else{
            throw new IllegalStateException("no se puede agregar platos a un pedido confirmado");
        }
    }
    public void confirmarPedido(){
        confirmar=true;
    }

    public double precioBebida(){
        double total=0;
        for(ItemPedidoBebida B: bebidas){
            total+=(B.getBebida().getPrecio())*B.getCantidad();

        }
        return  total;
    }
    public double precioPlato(){
        double total=0;
        for(ItemPedidoPlato P: platos){
            total+=(P.getPlato().getPrecio())*P.getCantidad();

        }
        return  total;
    }

    List<ItemPedidoBebida> getBebidas(){
        return bebidas;
    }
    List<ItemPedidoPlato> getPlatos(){
        return platos;
    }
}
