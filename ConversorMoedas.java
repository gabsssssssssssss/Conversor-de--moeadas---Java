import java.util.Scanner;

public class ConversorMoedas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 1. Definir as taxas de câmbio (valores fixos)
        final double TAXA_DOLAR = 5.20;
        final double TAXA_EURO = 5.60;
        final double TAXA_LIBRA = 6.50;

        double valorReais;
        double valorDolar, valorEuro, valorLibra;

        // 2. Pedir o valor em Reais ao usuário
        System.out.println("--- Conversor de Moedas ---");
        System.out.print("Digite o valor em Reais (R$): ");
        valorReais = scanner.nextDouble();

        // 3. Realizar as conversões
        valorDolar = valorReais / TAXA_DOLAR;
        valorEuro = valorReais / TAXA_EURO;
        valorLibra = valorReais / TAXA_LIBRA;

        // 4. Exibir os resultados formatados
        System.out.println("\n--- Resultados ---");
        System.out.printf("Valor em Dólar (USD): %.2f%n", valorDolar);
        System.out.printf("Valor em Euro (EUR): %.2f%n", valorEuro);
        System.out.printf("Valor em Libra (GBP): %.2f%n", valorLibra);

        scanner.close();
    }
}