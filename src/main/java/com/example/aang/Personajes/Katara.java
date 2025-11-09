package com.example.aang.Personajes;

import com.example.aang.Interfaces.IMaestroAgua;

public class Katara extends MaestroUnElemento implements IMaestroAgua {
    public Katara() {
        super("Katara", "Agua");
    }

    public Katara(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Katara y te ataco");
    }

    @Override
    public void controlarAgua() {
        atacar();
        System.out.println("Yo controlo el agua");
    }
}
