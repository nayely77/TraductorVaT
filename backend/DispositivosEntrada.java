package backend;

import java.io.*;
import java.util.*;

/**
 * Representa un dispositivo de entrada (e.g., micrófono, teclado especial).
 */
public class DispositivosEntrada {

    public String id;
    public String tipo;
    public String calidad;
    public String descripcion;

    /**
     * Constructor por defecto
     */
    public DispositivosEntrada() {
    }

    /**
     * Constructor con parámetros
     */
    public DispositivosEntrada(String id, String tipo, String calidad, String descripcion) {
        this.id = id;
        this.tipo = tipo;
        this.calidad = calidad;
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "DispositivosEntrada [id=" + id + ", tipo=" + tipo + ", calidad=" + calidad + ", descripcion=" + descripcion + "]";
    }
}