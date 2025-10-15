package org.example;

public class CuentaBancaria {
    private int dinero;

    public int getCuentaBancaria(){
        return dinero;
    }

    public void agregarDinero(int din){
        if(din > 0) {
            dinero += din;
            //System.out.println("dinero Agregado Correctamente");
        }
    }
    public void quitarDinero(int din){

        if(dinero < din){
            throw new IllegalArgumentException("Dinero no disponible");
        }
        else{
            dinero -= din;
            //System.out.println("El dinero se extrajo correctamente, tu cuenta ahora tiene:" + dinero);
        }
    }
}
