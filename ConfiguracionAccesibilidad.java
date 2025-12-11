import java.io.*;
import java.util.*;

/**
 * Representa la configuración de accesibilidad de un usuario.
 */
public class ConfiguracionAccesibilidad {

    public String id;
    public String tamañoFuente;
    public String colorTexto;
    public String colorFondo;
    public int velocidadActualizacion; // Corregido de 'integer' a 'int'

    /**
     * Constructor por defecto
     */
    public ConfiguracionAccesibilidad() {
    }

    /**
     * Constructor con parámetros
     */
    public ConfiguracionAccesibilidad(String id, String tamañoFuente, String colorTexto, String colorFondo, int velocidadActualizacion) {
        this.id = id;
        this.tamañoFuente = tamañoFuente;
        this.colorTexto = colorTexto;
        this.colorFondo = colorFondo;
        this.velocidadActualizacion = velocidadActualizacion;
    }

    @Override
    public String toString() {
        return "ConfiguracionAccesibilidad [id=" + id + ", tamañoFuente=" + tamañoFuente + ", colorTexto=" + colorTexto + ", colorFondo=" + colorFondo + ", velocidadActualizacion=" + velocidadActualizacion + "]";
    }
}