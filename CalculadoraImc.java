import java.text.DecimalFormat;
import java.util.Scanner;

public class CalculadoraImc {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu peso em kg: ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura: ");
        double altura = scanner.nextDouble();

        double imc = peso / (altura + altura);

        DecimalFormat decimal = new DecimalFormat("0.00");
        String valorCorreto = decimal.format(imc);

        System.out.println("Seu IMC é: " + valorCorreto);

        scanner.close();
    }
}
