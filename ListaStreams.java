import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListaStreams {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite o tamanho da lista: ");
        int tamanho = Integer.parseInt(scanner.nextLine().trim());

        // Garante que o tamanho seja válido (>= 0), usando um laço estruturado
        while (tamanho < 0) {
            System.out.print("Tamanho inválido. Digite um valor >= 0: ");
            tamanho = Integer.parseInt(scanner.nextLine().trim());
        }

        List<Integer> lista = new ArrayList<>();

        
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Digite o valor #" + (i + 1) + ": ");
            int valor = Integer.parseInt(scanner.nextLine().trim());
            lista.add(valor);
        }



        List<Integer> pares = lista.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        List<Integer> dobrados = lista.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());

     
        List<Integer> ordenados = lista.stream()
                .sorted()
                .collect(Collectors.toList());

 
        System.out.println("\nNúmeros pares: " + pares);
        System.out.println("Valores dobrados: " + dobrados);
        System.out.println("Valores em ordem crescente: " + ordenados);

        System.out.println("\nLista original:");
        lista.forEach(valor -> System.out.println(valor));

        scanner.close();
    }
}
