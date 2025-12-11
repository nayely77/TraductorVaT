import java.io.*;
import java.util.*;

/**
 * Representa una transcripción generada.
 */
public class Transcripcion {

    public int id;
    public String generado; // Corregido de 'string' a 'String'

    /**
     * Constructor por defecto
     */
    public Transcripcion() {
    }

    /**
     * Constructor con parámetros
     */
    public Transcripcion(int id, String generado) {
        this.id = id;
        this.generado = generado;
    }

    @Override
    public String toString() {
        // Muestra un extracto para no saturar la consola
        return "Transcripcion [id=" + id + ", generado (extracto)=" + generado.substring(0, Math.min(generado.length(), 20)) + "...]";
    }
}