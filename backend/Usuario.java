package backend;

import java.io.*;
import java.util.*;
import java.util.List;
import java.util.ArrayList;

public class Usuario {

    public int id;
    public String nombre;
    public String tipoDiscapacidad; 

    // Relaciones:
    public ConfiguracionAccesibilidad configuracionAccesibilidad;
    public List<SesionTranscripcion> sesionesTranscripcion = new ArrayList<>();

    /**
     * Constructor por defecto
     */
    public Usuario() {
    }

    /**
     * Constructor completo
     */
    public Usuario(int id, String nombre, String tipoDiscapacidad, ConfiguracionAccesibilidad config) {
        this.id = id;
        this.nombre = nombre;
        this.tipoDiscapacidad = tipoDiscapacidad;
        this.configuracionAccesibilidad = config;
    }

    // Método para manejar la relación 0..* con SesionTranscripcion
    public void addSesionTranscripcion(SesionTranscripcion sesion) {
        this.sesionesTranscripcion.add(sesion);
    }

    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + ", tipoDiscapacidad=" + tipoDiscapacidad + "]";
    }
}