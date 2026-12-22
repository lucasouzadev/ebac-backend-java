import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class GruposPorSexo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Pares nome-sexo separados por vírgula (Ana-F,João-M):");
            if (!scanner.hasNextLine()) {
                return;
            }

            List<String> femininos = new ArrayList<>();
            List<String> masculinos = new ArrayList<>();
            for (String entrada : scanner.nextLine().split(",")) {
                String[] par = entrada.strip().split("\\s*[-;:]\\s*(?=[^-;:]+$)", 2);
                if (par.length != 2 || par[0].isBlank()) {
                    continue;
                }
                switch (par[1].strip().toUpperCase(Locale.ROOT)) {
                    case "F", "FEMININO" -> femininos.add(par[0].strip());
                    case "M", "MASCULINO" -> masculinos.add(par[0].strip());
                    default -> System.out.println("Entrada inválida: " + entrada);
                }
            }
            System.out.println("Feminino: " + femininos);
            System.out.println("Masculino: " + masculinos);
        }
    }
}
