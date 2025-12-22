package backend;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class AppConsola {

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("DEMO DE HU01 y HU02 (Servicios de Backend)");
        System.out.println("=====================================================");

        // 1. PREPARACIÓN DE OBJETOS BASE
        // HU03: Configuración para el usuario (usado por el frontend para estilos)
        ConfiguracionAccesibilidad config = new ConfiguracionAccesibilidad(
            "C001", "Grande", "Amarillo", "Negro", 500
        );
        Usuario usuarioDemo = new Usuario(
            500, "Carlos Rojas", "Auditiva media", config
        );
        DispositivosEntrada microfono = new DispositivosEntrada(
            "D-USB-01", "Micrófono Headset", "Media", "Auriculares con micrófono"
        );
        
        // 2. INICIALIZAR SERVICIOS
        ServicioTranscripcion servicioTranscripcion = new ServicioTranscripcion();
        ServicioHistorial servicioHistorial = new ServicioHistorial();


        // === IMPLEMENTACIÓN HU01: INICIAR Y TRANSCRBIR EN TIEMPO REAL ===
        System.out.println("\n--- [HU01] INICIO DE TRANSCRIPCIÓN ---");
        
        SesionTranscripcion sesionActiva = servicioTranscripcion.iniciarSesion(usuarioDemo, microfono);
        
        // Simular baja latencia (RF01 - CA3)
        servicioTranscripcion.procesarSegmento(sesionActiva, "¡Hola! Bienvenidos a la reunión de hoy.");
        servicioTranscripcion.procesarSegmento(sesionActiva, "El tema principal será la implementación del nuevo sistema.");
        servicioTranscripcion.procesarSegmento(sesionActiva, "Gracias por su atención. Fin de la transcripción.");

        servicioTranscripcion.finalizarSesion(sesionActiva, 15);


        // === IMPLEMENTACIÓN HU02: GUARDAR TRANSCRIPCIÓN ===
        System.out.println("\n--- [HU02] GUARDAR TRANSCRIPCIÓN ---");
        
        HistorialSesion historialGuardado = servicioHistorial.guardarTranscripcion(
            sesionActiva, 
            "PDF", // RF02-CA1: Formato
            "Reunión de Implementación 2025", // RF02-CA3: Título
            Arrays.asList("ProyectoX", "SistemaNuevo") // RF02-CA3: Etiquetas
        );

        if (historialGuardado != null) {
            System.out.println("\n[REGISTRO] Sesión ID " + sesionActiva.id + " completada y guardada.");
        }


        // 4. CONSULTAR Y MOSTRAR DETALLES FINALES
        System.out.println("\n=====================================================");
        System.out.println("RESULTADO FINAL (Sesión ID: " + sesionActiva.id + ")");
        System.out.println("=====================================================");
        
        System.out.println("Sesión: " + sesionActiva.toString() + "");
        
        System.out.println("\n Detalles del Usuario (HU03 - Configuración):");
        System.out.println("  " + sesionActiva.usuario.toString() + "");
        System.out.println("  - Config.: " + sesionActiva.usuario.configuracionAccesibilidad.toString() + "");

        System.out.println("\n Historial de Guardado (HU02):");
        System.out.println("  " + sesionActiva.historial.toString() + "");

        System.out.println("\nTranscripción Generada (" + sesionActiva.transcripciones.size() + " Segmentos):");
        for (Transcripcion t : sesionActiva.transcripciones) {
            System.out.println("  " + t.toString() + ""); 
        }

    }
}