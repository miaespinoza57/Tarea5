package com.example.aang.Personajes;

import com.example.aang.Interfaces.IEstratega;

public class Soka extends Personaje implements IEstratega {
    private boolean tengoboomeran;
    private String estadoAnimo;

    public Soka() {
        super("soka","Agua");
    }

    public Soka(String nombre, String nacion) {
        super(nombre,nacion);
    }

    public void setTengoboomeran(boolean tengoboomeran){
        this.tengoboomeran=tengoboomeran;
    }
    public boolean getTengoboomeran(){
        return tengoboomeran;
    }
    public String toString(){
        return "Yo soy "+nombre+" "+nacion+" "+estadoAnimo;
    }

    @Override
    public void planearBatalla() {
        System.out.println("No tengo poderes pero puedo predecir los movimientos del oponente, soy un estratega y líder en batalla");
    }
}
