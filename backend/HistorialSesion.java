package backend;

import java.io.*;
import java.util.*;
import java.util.Date; 

/**
 * Representa el historial de una sesión guardada.
 * (Parte de HU02 - RF02)
 */
public class HistorialSesion {

    public String id;
    public Date fechaGuardado; 
    public String formato;     

    /**
     * Constructor por defecto
     */
    public HistorialSesion() {
    }

    /**
     * Constructor con parámetros
     */
    public HistorialSesion(String id, Date fechaGuardado, String formato) {
        this.id = id;
        this.fechaGuardado = fechaGuardado;
        this.formato = formato;
    }

    @Override
    public String toString() {
        return "HistorialSesion [id=" + id + ", fechaGuardado=" + fechaGuardado + ", formato=" + formato + "]";
    }
}