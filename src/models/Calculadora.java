package models;
import java.util.Scanner;

public class Calculadora {
    public Scanner input = new Scanner(System.in);


    public void adicao() {
        System.out.println("Digite um numero: ");
        int numero1 = input.nextInt();
        System.out.println("Digite outro numero: ");
        int numero2 = input.nextInt();


        System.out.println("Resultado: " + (numero1 + numero2));
    }

    public void subtrair() {
        System.out.println("Digite um numero: ");
        int numero1 = input.nextInt();
        System.out.println("Digite outro numero: ");
        int numero2 = input.nextInt();

        System.out.println("Resultado: " + (numero1 - numero2));
    }

    public void multiplicar() {
        System.out.println("Digite um numero: ");
        int numero1 = input.nextInt();
        System.out.println("Digite outro numero: ");
        int numero2 = input.nextInt();

        System.out.println("Resultado: " + (numero1 * numero2));
    }

    public void dividir() {
        System.out.println("Digite um numero: ");
        double numero1 = input.nextDouble();
        System.out.println("Digite outro numero: ");
        double numero2 = input.nextDouble();

        if (numero2 == 0) {
            System.out.println("Não da pra dividir por zero");

        } else {
            System.out.println("Resultado: " + (numero1 / numero2));
        }
    }
}

