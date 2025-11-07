package org.example;

import org.apache.commons.cli.*;
import org.apache.commons.cli.help.HelpFormatter;

import java.io.IOException;

import static org.example.Util.sop;

public class ApacheCommonsCLI {

    /**
     * Requiere dependencia commons-cli:commons-cli:1.10.0
     * Ejemplo: $ ./gradlew run --args='-a uno --verboso --opcion "one two three"'
     * @param args CLI args
     */
    public static void procesarConApacheCommonsCLI(String[] args) {
        sop("Apache Commons CLI");
        sop("");
        Options opciones = new Options();
        opciones.addOption(
                Option.builder("a")
                        .longOpt("append")
                        .hasArg(true)
                        .required(false)
                        .desc("Si se anexa al resto")
                        .get()
        );
        opciones.addOption(
                Option.builder("o")
                        .longOpt("opcion")
                        .hasArg(true)
                        .required(true)
                        .desc("Opción 1 descripción lorem ipsum")
                        .get()
        );
        opciones.addOption(
                Option.builder("v")
                        .longOpt("verboso")
                        .hasArg(false)
                        .required(false)
                        .desc("Muestra mensajes de manera verbosa")
                        .get()
        );

        HelpFormatter helpFormatter = HelpFormatter.builder().get();
        try {
            helpFormatter.printHelp(
                    "Learning CLI Args Apache Commons CLI",
                    "Cabecera",
                    opciones,
                    "Pié de página",
                    true
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        DefaultParser parser = new DefaultParser();
        try {
            CommandLine commandLine = parser.parse(opciones, args);
            String append = commandLine.getOptionValue("a");
            String opcion = commandLine.getOptionValue("opcion");
            String verboso = commandLine.getOptionValue("verboso");

            sop("append="+append);
            sop("opcion="+opcion);
            sop("verboso="+commandLine.hasOption("verboso"));

        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }

}
