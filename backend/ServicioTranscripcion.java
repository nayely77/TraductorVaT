package backend;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 * Gestiona la lógica de iniciar y simular una transcripción en tiempo real.
 * Implementa la lógica principal de la HU 01 (RF01).
 */
public class ServicioTranscripcion {

    private int contadorSesiones = 1000;
    
    /**
     * Simula el inicio de una sesión de transcripción (RF01 - CA1, CA4).
     */
    public SesionTranscripcion iniciarSesion(Usuario usuario, DispositivosEntrada dispositivo) {
        System.out.println(">>> [ServicioTranscripcion] Iniciando sesión (simulando < 2s)...");
        
        SesionTranscripcion nuevaSesion = new SesionTranscripcion(
            ++contadorSesiones, 
            new Date(), 
            0,
            "Escuchando", // RF01-CA4: Estado inicial 'Escuchando'
            usuario, 
            dispositivo
        );
        
        usuario.addSesionTranscripcion(nuevaSesion);
        
        System.out.println(">>> [ServicioTranscripcion] Sesión " + nuevaSesion.id + " iniciada. Estado: " + nuevaSesion.estado);
        return nuevaSesion;
    }

    /**
     * Simula el procesamiento y adición de un segmento de voz transcrito (RF01 - CA3, CA4).
     */
    public void procesarSegmento(SesionTranscripcion sesion, String textoGenerado) {
        System.out.println(">>> [ServicioTranscripcion] Procesando audio... Estado: Procesando");
        
        Transcripcion nuevoSegmento = new Transcripcion(
            sesion.transcripciones.size() + 1, 
            textoGenerado
        );
        
        sesion.addTranscripcion(nuevoSegmento);
        
        sesion.estado = "Mostrando"; // RF01-CA4: Muestra el texto (simulando baja latencia CA3)
        System.out.println(">>> [ServicioTranscripcion] Segmento " + nuevoSegmento.id + " añadido. Latencia OK.");
    }
    
    /**
     * Finaliza la sesión de transcripción.
     */
    public void finalizarSesion(SesionTranscripcion sesion, int duracion) {
        sesion.duracionMinutos = duracion;
        sesion.estado = "Finalizada";
        System.out.println(">>> [ServicioTranscripcion] Sesión " + sesion.id + " finalizada con " + duracion + " minutos.");
    }
}