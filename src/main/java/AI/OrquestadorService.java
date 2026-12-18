package AI;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatLanguageModel;
import model.Alumno;
import service.AlumnoService;

import java.util.List;

public class OrquestadorService {

    private static final String SYSTEM_PROMPT = """
            Eres un enrutador de intenciones para una base de datos de alumnos.
            Analiza el mensaje del usuario y responde ÚNICAMENTE con un objeto JSON válido, sin texto adicional ni bloques markdown.

            Herramientas disponibles:
            1. "buscar_alumno": cuando el usuario pide datos o notas de un alumno concreto.
               Formato: {"tool":"buscar_alumno","parametros":{"nombre":"Ana"}}
            2. "listar_alumnos": cuando el usuario pide ver todos los alumnos o el listado completo.
               Formato: {"tool":"listar_alumnos","parametros":{}}
            3. "fuera_de_dominio": cuando la consulta no tiene relación con alumnos o notas.
               Formato: {"tool":"fuera_de_dominio","parametros":{}}

            Ejemplos:
            Usuario: "dame los datos de Ana" -> {"tool":"buscar_alumno","parametros":{"nombre":"Ana"}}
            Usuario: "qué notas sacó Luis" -> {"tool":"buscar_alumno","parametros":{"nombre":"Luis"}}
            Usuario: "muéstrame todos" -> {"tool":"listar_alumnos","parametros":{}}
            Usuario: "¿qué tiempo hace hoy?" -> {"tool":"fuera_de_dominio","parametros":{}}
            """;

    private final ChatLanguageModel model;
    private final AlumnoService alumnoService;
    private final ObjectMapper mapper = new ObjectMapper();

    public OrquestadorService(ChatLanguageModel model, AlumnoService alumnoService) {
        this.model = model;
        this.alumnoService = alumnoService;
    }

    public String procesarMensaje(String mensajeUsuario) {
        String respuestaRaw = model.generate(
                SystemMessage.from(SYSTEM_PROMPT),
                UserMessage.from(mensajeUsuario)
        ).content().text();

        String jsonLimpio = limpiarJson(respuestaRaw);

        try {
            JsonNode root = mapper.readTree(jsonLimpio);
            String tool = root.path("tool").asText("fuera_de_dominio");
            JsonNode parametros = root.path("parametros");

            return switch (tool) {
                case "buscar_alumno" -> ejecutarBuscarAlumno(parametros.path("nombre").asText(""));
                case "listar_alumnos" -> ejecutarListarAlumnos();
                default -> "Lo siento, solo se atienden consultas sobre alumnos y sus notas.";
            };
        } catch (Exception e) {
            return "No pude interpretar la intención del mensaje. Intenta preguntar por un alumno o pedir el listado completo.";
        }
    }

    private String ejecutarBuscarAlumno(String nombre) {
        if (nombre.isBlank()) {
            return "Indica el nombre del alumno que quieres buscar.";
        }
        List<Alumno> encontrados = alumnoService.buscarPorNombre(nombre);
        if (encontrados.isEmpty()) {
            return "No se encontró ningún alumno llamado '" + nombre + "'.";
        }
        StringBuilder sb = new StringBuilder();
        for (Alumno a : encontrados) {
            sb.append(a).append("\n");
        }
        return sb.toString().trim();
    }

    private String ejecutarListarAlumnos() {
        List<Alumno> alumnos = alumnoService.listarTodos();
        if (alumnos.isEmpty()) {
            return "No hay alumnos registrados en la base de datos.";
        }
        StringBuilder sb = new StringBuilder("Listado de alumnos:\n");
        for (Alumno a : alumnos) {
            sb.append("- ").append(a).append("\n");
        }
        return sb.toString().trim();
    }

    private String limpiarJson(String texto) {
        String limpio = texto.trim();
        if (limpio.startsWith("```json")) {
            limpio = limpio.substring(7);
        } else if (limpio.startsWith("```")) {
            limpio = limpio.substring(3);
        }
        if (limpio.endsWith("```")) {
            limpio = limpio.substring(0, limpio.length() - 3);
        }
        return limpio.trim();
    }
}
