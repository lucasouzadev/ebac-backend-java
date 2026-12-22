import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Filtro {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Pares nome-sexo separados por vírgula (Ana-F,João-M):");
            if (!scanner.hasNextLine()) {
                return;
            }
            List<String> mulheres = somenteMulheres(scanner.nextLine());
            mulheres.forEach(System.out::println);
        }
    }

    static List<String> somenteMulheres(String entrada) {
        return Arrays.stream(entrada.split(","))
                .map(par -> par.strip().split("\\s*[-;:]\\s*(?=[^-;:]+$)", 2))
                .filter(par -> par.length == 2 && !par[0].isBlank())
                .filter(par -> par[1].equalsIgnoreCase("F") || par[1].equalsIgnoreCase("Feminino"))
                .map(par -> par[0].strip())
                .toList();
    }
}
