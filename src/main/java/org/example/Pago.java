package org.example;

public class Pago {
    private Pedido pedido;
    private String tarjeta;//Visa, Mastercard, ComarcaPlus, Otra
    private double propina;//0.02(2%), 0.03(3%) o 0.05(5%)

    //tipos de tarjeta
    public static final String VISA = "VISA";
    public static final String MASTERCARD = "MASTERCARD";
    public static final String COMARCA_PLUS = "COMARCA_PLUS";
    public static final String OTRA = "OTRA";

    public Pago(Pedido pedido, String tarjeta, double propina){
        validarPropina(propina);
        this.pedido = pedido;
        this.tarjeta = tarjeta;
        this.propina = propina;
    }

    public double calcularTotal(){
        double bebidas = pedido.precioBebida();
        double platos = pedido.precioPlato();
        double total = bebidas + platos;

        //Descuento
        total = this.descuento(total,bebidas,platos);

        //total con propina
        total += total * propina;
        return total;
    }

    private void validarPropina(double propina){
        if(propina != 0.02 && propina != 0.03 && propina != 0.05){
            throw new IllegalArgumentException("Propina inválida: " + propina);
        }
    }

    public double descuento(double total, double bebidas, double platos){
        if(tarjeta.equalsIgnoreCase(VISA)){
            total -= bebidas * 0.03;
        } else if(tarjeta.equalsIgnoreCase(MASTERCARD)){
            total -= platos * 0.02;
        } else if(tarjeta.equalsIgnoreCase(COMARCA_PLUS)){
            total -= total * 0.02;
        }
        return  total;
    }

}
