package org.example;

import java.util.Arrays;

import static org.example.Util.*;
import static org.example.ApacheCommonsCLI.*;
import static org.example.jcommander.AppJCommander.procesarConJCommander;

public class App {
    public static void main(String[] args) {
        separacion();
        procesarArgs(args);
        sop("");
        // -------------------------------
        separacion();
        procesarSystemProperties();
        sop("");
        // -------------------------------
        separacion();
        procesarEnvVars();
        sop("");
        // -------------------------------
        separacion();
        procesarConApacheCommonsCLI(args);
        sop("");
        // -------------------------------
        separacion();
        procesarConJCommander(args);
        sop("");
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

}
