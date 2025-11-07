package org.example;

public class Util {
    public static void separacion(String s) {
        int cant = 40;
        sop( s.repeat(cant) );
        sop( s.repeat(cant) );
    }
    public static void separacion() { separacion("#"); }
    public static void sop(String s) {
        System.out.println(s);
    }
}
