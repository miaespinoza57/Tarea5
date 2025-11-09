package com.example.aang.Personajes;

import com.example.aang.Interfaces.IMaestroFuego;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {
    public Zuko(String nombre, String nacion) {
        super("Zuko", "Fuego");
    }

    @Override
    public void controlarFuego() {
        atacar();
        System.out.println("Soy un maestro controlando el fuego");
    }

    @Override
    public void atacar() {
        System.out.println("Al final soy bueno pero aun puedo atacarte");
    }
}
