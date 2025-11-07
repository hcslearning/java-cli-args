package org.example.jcommander;

import com.beust.jcommander.JCommander;

import static org.example.Util.sop;

public class AppJCommander {

    public static void procesarConJCommander(String[] args) {
        Opciones opciones = new Opciones();
        JCommander jCommander = JCommander.newBuilder()
                .addObject(opciones)
                .build();
        jCommander.parse(args);

        sop("JCommander");
        sop("");
        jCommander.usage();
        sop("");
        sop("append="+opciones.getAppend());
        sop("opcion="+opciones.getOpcion());
        sop("verboso="+opciones.isVerboso());
    }

}
