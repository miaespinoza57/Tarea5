package com.example.aang.Personajes;

import com.example.aang.Interfaces.IMaestroFuego;
import com.example.aang.Interfaces.ISabio;

public class Iroh extends MaestroUnElemento implements IMaestroFuego, ISabio {
    public Iroh(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void controlarFuego() {
        atacar();
System.out.println("Soy el exgeneral del reino de fuego, tengo el fuego totalmete controlado");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("Adelante soy un sabio impresionante, creo que necesitas un consejo.");
    }

    @Override
    public void atacar() {

        System.out.println("Soy el exgeneral del reino de fuego, recuerda y te puedo atacar");
    }
}
