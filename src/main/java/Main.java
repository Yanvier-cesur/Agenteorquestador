import AI.ModelFactory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ChatLanguageModel model = ModelFactory.getModel();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Chat iniciado. Escribe 'salir' para terminar.");
        while (true) {
            System.out.print("\nTú: ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("salir")) {
                break;
            }
            System.out.println("IA: " + model.generate(input));
        }
        scanner.close();
    }
}