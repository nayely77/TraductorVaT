import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class AppConsola {

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("Funcionalidad Básica: Registro y Consulta de Sesión");
        System.out.println("=====================================================");

        // 1. PREPARACIÓN DE OBJETOS BASE (Quemando Datos)

        // 1.1 Crear Configuración de Accesibilidad
        ConfiguracionAccesibilidad config = new ConfiguracionAccesibilidad(
            "C001", "Mediano", "Amarillo", "Azul Oscuro", 800
        );
        
        // 1.2 Crear Usuario y asociar la Configuración
        Usuario usuarioDemo = new Usuario(
            500, "Carlos Rojas", "Auditiva media", config
        );

        // 1.3 Crear Dispositivo de Entrada
        DispositivosEntrada microfono = new DispositivosEntrada(
            "D-USB-01", "Micrófono Headset", "Media", "Auriculares con micrófono"
        );

        // 1.4 Crear Historial
        HistorialSesion historial = new HistorialSesion(
            "H-20251210-A", new Date(), "PDF"
        );


        // 2. REGISTRAR LA SESIÓN DE TRANSCRIPCIÓN

        System.out.println("\n[REGISTRO] Iniciando Sesión ID 1001...");
        
        // Crear la Sesión (llamando al constructor corregido)
        SesionTranscripcion sesion = new SesionTranscripcion(
            1001, new Date(), 20, "Finalizada", usuarioDemo, microfono
        );
        
        // Asociar el Historial (usando el método corregido setHistorial)
        sesion.setHistorial(historial);
        
        // Añadir las Transcripciones (usando el método corregido addTranscripcion)
        sesion.addTranscripcion(new Transcripcion(1, "¡Hola! Bienvenidos a la reunión de hoy."));
        sesion.addTranscripcion(new Transcripcion(2, "El tema principal será la implementación del nuevo sistema."));
        sesion.addTranscripcion(new Transcripcion(3, "Gracias por su atención. Fin de la transcripción."));

        // Añadir la sesión al usuario para la relación 0..*
        usuarioDemo.addSesionTranscripcion(sesion);
        
        System.out.println("[REGISTRO] Sesión ID " + sesion.id + " completada y guardada.");


        // 3. CONSULTAR Y MOSTRAR DETALLES DE LA SESIÓN

        System.out.println("\n=====================================================");
        System.out.println("RESULTADO DE LA CONSULTA (Sesión ID: " + sesion.id + ")");
        System.out.println("=====================================================");
        
        System.out.println("Sesión: " + sesion.toString());
        
        System.out.println("\n Detalles del Usuario:");
        System.out.println("  " + sesion.usuario.toString());
        System.out.println("  - Config.: " + sesion.usuario.configuracionAccesibilidad.toString());

        System.out.println("\n Dispositivo Utilizado:");
        System.out.println("  " + sesion.dispositivo.toString());

        System.out.println("\n Historial de Guardado:");
        System.out.println("  " + sesion.historial.toString());

        System.out.println("\nTranscripción Generada (" + sesion.transcripciones.size() + " Segmentos):");
        for (Transcripcion t : sesion.transcripciones) {
            System.out.println("  " + t.toString()); 
        }

    }
}