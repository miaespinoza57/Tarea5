package com.example.aang;

import com.example.aang.Interfaces.*;
import com.example.aang.Personajes.*;

import java.util.ArrayList;
import java.util.List;

public class ReunionEquipoAvatar {
    public static void main(String[] args){
        List<Personaje> equipoAvatar = new ArrayList<>();
        Aang aang = new Aang();
        aang.setEstadoAvatar(true);
        Katara katara = new Katara("Katara", "Tribu Agua");
        Soka soka = new Soka("Soka", "Tribu Agua");
        Toph toph = new Toph("Toph", "Reino Tierra");
        Zuko zuko = new Zuko("Zuko", "Reino Fuego");
        Iroh iroh = new Iroh("Iroh", "Reino Fuego");

        equipoAvatar.add(aang);
        equipoAvatar.add(katara);
        equipoAvatar.add(soka);
        equipoAvatar.add(toph);
        equipoAvatar.add(zuko);
        equipoAvatar.add(iroh);

        for (Personaje p : equipoAvatar) {
            p.presentacion();
            if (p instanceof Aang) {
                ((Aang) p).setEstadoAvatar(true);
            }
            if (p instanceof IEstratega) {
                IEstratega estratega = (IEstratega) p;
                estratega.planearBatalla();
            }

            if (p instanceof ISabio) {
                ISabio sabio = (ISabio) p;
                sabio.darConsejoFilosofico();
            }

            if (p instanceof IMaestroAgua) {
                IMaestroAgua maestroAgua = (IMaestroAgua) p;
                maestroAgua.controlarAgua();
            }

            if (p instanceof IMaestroTierra) {
                IMaestroTierra maestroTierra = (IMaestroTierra) p;
                maestroTierra.controlarTierra();
            }

            if (p instanceof IMaestroFuego) {
                IMaestroFuego maestroFuego = (IMaestroFuego) p;
                maestroFuego.controlarFuego();
            }

            if (p instanceof IMaestroAire) {
                IMaestroAire maestroAire = (IMaestroAire) p;
                maestroAire.controlarAire();
            }

            System.out.println("-------------------------------------------------");
        }

    }
}
