package org.example;

import org.apache.commons.cli.*;
import org.apache.commons.cli.help.HelpFormatter;

import java.io.IOException;
import java.util.Arrays;

import static org.example.Util.*;

public class App {
    public static void main(String[] args) {
        separacion();
        procesarArgs(args);
        // -------------------------------
        separacion();
        procesarSystemProperties();
        // -------------------------------
        separacion();
        procesarEnvVars();
        // -------------------------------
        separacion();
        procesarConApacheCommonsCLI(args);
        // -------------------------------
        separacion();
        procesarConJCommander();
    }

    /**
     * Ejemplo: $ ./gradlew run --args='-a uno -b dos -c "tres abc"'
     * @param args CLI args
     */
    private static void procesarArgs(String[] args) {
        if(args.length > 0) {
            sop("Mostrando args:");
            sop( Arrays.asList(args).toString() );
        }
    }

    /**
     * Para que funcione correctamente con Gradle se pueden pasar las properties
     * a través de la configuración:
     * Archivo build.gradle.kts
     * application {
     *     applicationDefaultJvmArgs = listOf("-Dprueba=valor", "-Dotro=valor2")
     * }
     */
    private static void procesarSystemProperties() {
        String prueba = System.getProperty("prueba");
        String otro = System.getProperty("otro");
        sop("Mostrando System Properties:");
        sop("prueba="+prueba);
        sop("otro="+otro);
    }

    /**
     * $ USUARIO=juan CONTRASENA=1234 ./gradlew run
     */
    private static void procesarEnvVars() {
        String usuario = System.getenv("USUARIO");
        String contrasena = System.getenv("CONTRASENA");
        sop("Mostrando Variables del Entorno:");
        sop("USUARIO="+usuario);
        sop("CONTRASENA="+contrasena);
    }

    /**
     * Requiere dependencia commons-cli:commons-cli:1.10.0
     * Ejemplo: $ ./gradlew run --args='-a uno --verboso --opcion "one two three"'
     * @param args CLI args
     */
    private static void procesarConApacheCommonsCLI(String[] args) {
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

    private static void procesarConJCommander() {

    }

}
