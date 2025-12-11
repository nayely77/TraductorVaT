import java.io.*;
import java.util.*;
import java.util.Date; 

/**
 * Representa el historial de una sesión guardada.
 */
public class HistorialSesion {

    public String id;
    public Date fechaGuardado; // Corregido de 'date' a 'Date'
    public String formato;     // Corregido de 'string' a 'String'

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