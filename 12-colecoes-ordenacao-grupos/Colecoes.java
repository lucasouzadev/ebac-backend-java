import java.text.Collator;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Colecoes {
    public static void main(String[] args) {
        var ordem = Collator.getInstance(Locale.forLanguageTag("pt-BR"));
        ordem.setStrength(Collator.SECONDARY);
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nomes separados por vírgula: ");
            if (scanner.hasNextLine()) {
                List<String> nomes = Arrays.stream(scanner.nextLine().split(","))
                        .map(String::strip).filter(nome -> !nome.isBlank()).sorted(ordem).toList();
                System.out.println(nomes);
            }
        }
    }
}
