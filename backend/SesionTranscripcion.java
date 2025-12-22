package backend;

import java.io.*;
import java.util.*;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 * Representa una sesión de transcripción.
 */
public class SesionTranscripcion {

    public int id;
    public Date fechaHoraInicio; 
    public int duracionMinutos; 
    public String estado;       

    // Relaciones:
    public Usuario usuario; 
    public DispositivosEntrada dispositivo;
    public HistorialSesion historial;
    public List<Transcripcion> transcripciones = new ArrayList<>();

    /**
     * Constructor por defecto
     */
    public SesionTranscripcion() {
    }

    /**
     * Constructor con parámetros básicos
     */
    public SesionTranscripcion(int id, Date fechaHoraInicio, int duracionMinutos, String estado, Usuario usuario, DispositivosEntrada dispositivo) {
        this.id = id;
        this.fechaHoraInicio = fechaHoraInicio;
        this.duracionMinutos = duracionMinutos;
        this.estado = estado;
        this.usuario = usuario;
        this.dispositivo = dispositivo;
    }

    // Método para manejar la relación 1...* con Transcripcion
    public void addTranscripcion(Transcripcion transcripcion) {
        this.transcripciones.add(transcripcion);
    }
    
    // Método para establecer la relación 1 con HistorialSesion
    public void setHistorial(HistorialSesion historial) {
        this.historial = historial;
    }

    @Override
    public String toString() {
        return "SesionTranscripcion [id=" + id + ", estado=" + estado + ", fechaHoraInicio=" + fechaHoraInicio + ", duracionMinutos=" + duracionMinutos + "]";
    }
}