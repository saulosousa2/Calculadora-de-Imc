import java.util.Scanner;

public class CalculadoraImc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("insira sua altura: ");
        double altura = scanner.nextDouble();
        System.out.println("insira seu peso em kg: ");
        double peso = scanner.nextDouble();
        double imc = peso / (altura * altura);
        System.out.printf("seu IMC é %.2f %n", imc);

        if (imc < 18.5) {
            System.out.println("voce esta no grupo abaixo do peso ideal ");
        }
        else if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("voce esta no grupo de peso adequado ");
        }
        else if (imc >= 25.0 && imc <= 29.9) {
            System.out.println("voce esta no grupo de sobrepeso ");
        }
        else if (imc >= 30.0 && imc <= 34.9) {
            System.out.println("voce esta no grupo de obesidade grau I");
        }
        else if (imc >= 35.0 && imc <= 39.9) {
            System.out.println("voce esta no grupo de obesidade grau II");
        } else {
            System.out.println("voce esta no grupo de obesidade grau III");
        }
        scanner.close();



    }
}
