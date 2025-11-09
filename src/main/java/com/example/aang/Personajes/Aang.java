package com.example.aang.Personajes;

import com.example.aang.Interfaces.IMaestroAgua;
import com.example.aang.Interfaces.IMaestroAire;
import com.example.aang.Interfaces.IMaestroFuego;
import com.example.aang.Interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAgua, IMaestroAire, IMaestroFuego, IMaestroTierra {
    private boolean estadoAvatar;
    public Aang(String nombre,String nacion,String estadoAnimo){
        super("Aang","Aire del este","Feliz");
    }

    public Aang() {
        super("Aang","Aire del este","Feliz");
    }

    @Override
    public void controlarAgua() {
        if(estadoAvatar){
            System.out.println("Ataque de agua, con todo el poder de mis vidas pasadas");
        }
        else{System.out.println("Ataque control");}
    }

    @Override
    public void controlarAire() {
        if(estadoAvatar){
            System.out.println("Ataque de aire, con todo el poder de mis vidas pasadas");
        }
        else{System.out.println("Ataque control");}
    }

    @Override
    public void controlarFuego() {
        if(estadoAvatar){
            System.out.println("Ataque de fuego, con todo el poder de mis vidas pasadas");
        }
        else{System.out.println("Ataque control");}
    }

    @Override
    public void controlarTierra() {
        if(estadoAvatar){
            System.out.println("Ataque de tierra, con todo el poder de mis vidas pasadas");
        }
        else{System.out.println("Ataque control");}
    }
    public void setEstadoAvatar(boolean estadoAvatar){
        this.estadoAvatar=estadoAvatar;
    }
}
