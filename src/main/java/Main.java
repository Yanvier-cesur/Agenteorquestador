import AI.ModelFactory;
import AI.OrquestadorService;
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import repository.AlumnoRepository;
import service.AlumnoService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("alumnosPU");
        AlumnoRepository repository = new AlumnoRepository(emf);
        AlumnoService alumnoService = new AlumnoService(repository);
        alumnoService.cargarDatosIniciales();

        ChatLanguageModel model = ModelFactory.getModel();
        OrquestadorService orquestador = new OrquestadorService(model, alumnoService);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Asistente de alumnos listo. Escribe 'salir' para terminar.");

        while (true) {
            System.out.print("\nTú: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("salir")) {
                System.out.println("¡Hasta luego!");
                break;
            }

            if (input.isEmpty()) {
                continue;
            }

            String respuesta = orquestador.procesarMensaje(input);
            System.out.println("Asistente:\n" + respuesta);
        }

        scanner.close();
        emf.close();
    }
}