package com.example.aang.Personajes;

import com.example.aang.Interfaces.IMaestroTierra;

public class Toph extends MaestroUnElemento implements IMaestroTierra {
    public Toph(String nombre, String nacion) {
        super("Toph", "Tierra");
    }

    @Override
    public void controlarTierra() {
        atacar();
        System.out.println("Puedo controlar la tierra");
    }

    @Override
    public void atacar() {
        System.out.println("Soy muy ruda y te desafio a pelear");
    }
}
