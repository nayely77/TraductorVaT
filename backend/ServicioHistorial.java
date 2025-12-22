package backend;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 * Gestiona el guardado de transcripciones en el historial.
 * Implementa la lógica principal de la HU 02 (RF02).
 */
public class ServicioHistorial {

    private int contadorHistorial = 1;

    /**
     * Guarda la transcripción generada de una sesión en un formato específico (RF02 - CA1, CA2, CA3).
     */
    public HistorialSesion guardarTranscripcion(SesionTranscripcion sesion, String formato, String tituloPersonalizado, List<String> etiquetas) {
        
        // RF02-CA1: Verificar formato
        if (!formato.equals("TXT") && !formato.equals("PDF") && !formato.equals("DOCX")) {
            System.err.println("!!! Formato de guardado no soportado: " + formato);
            return null;
        }

        // Crear el objeto HistorialSesion
        String historialId = "H-" + sesion.id + "-" + contadorHistorial++;
        HistorialSesion nuevoHistorial = new HistorialSesion(
            historialId, 
            new Date(), 
            formato
        );

        sesion.setHistorial(nuevoHistorial);

        // --- SIMULACIÓN DE CONTENIDO DE ARCHIVO (RF02-CA2: Metadatos) ---
        StringBuilder contenidoCompleto = new StringBuilder();
        contenidoCompleto.append("Título: ").append(tituloPersonalizado).append("\n"); // CA3
        contenidoCompleto.append("Fecha de Sesión: ").append(sesion.fechaHoraInicio).append("\n"); // CA2
        contenidoCompleto.append("Duración: ").append(sesion.duracionMinutos).append(" min\n"); // CA2
        contenidoCompleto.append("Formato Guardado: ").append(formato).append("\n"); // CA1
        contenidoCompleto.append("Etiquetas: ").append(String.join(", ", etiquetas)).append("\n"); // CA3
        contenidoCompleto.append("--- Transcripción Completa ---\n");
        for (Transcripcion t : sesion.transcripciones) {
            contenidoCompleto.append(t.generado).append("\n");
        }
        
        System.out.println(">>> [ServicioHistorial] Transcripción " + sesion.id + " guardada en formato " + formato + ".");
        
        return nuevoHistorial;
    }
}