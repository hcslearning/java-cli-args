package org.example.jcommander;

import com.beust.jcommander.Parameter;

public class Opciones {

    @Parameter(names = {"-a", "--append"}, required = true, description = "Si se anexa al resto")
    private String append;

    @Parameter(names = {"-o", "--opcion"}, required = true, description = "Opción 1 descripción lorem ipsum")
    private String opcion;

    @Parameter(names = {"-v", "--verboso"}, required = false, description = "Si muestra los mensajes de manera verbosa")
    private boolean verboso;

    public Opciones() {
    }

    public String getAppend() {
        return append;
    }

    public void setAppend(String append) {
        this.append = append;
    }

    public String getOpcion() {
        return opcion;
    }

    public void setOpcion(String opcion) {
        this.opcion = opcion;
    }

    public boolean isVerboso() {
        return verboso;
    }

    public void setVerboso(boolean verboso) {
        this.verboso = verboso;
    }
}
