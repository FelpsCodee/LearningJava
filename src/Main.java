import models.Carro;
import models.Calculadora;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
    Scanner opcao = new Scanner(System.in);
    Calculadora calc= new Calculadora();
      Carro cruze = new Carro("chevrolet","cruze",2020);

      cruze.mostrarInfo();

        System.out.println("Bem vindo A calc escolha sua opção");
        System.out.println("1 - adicao");
        System.out.println("2 - subtracao");
        System.out.println("3 - multiplicacao");
        System.out.println("0 - divisao");
        System.out.print("Escolha uma opção: ");
        int escolha = opcao.nextInt();
        System.out.println();

        switch (escolha) {
            case 1:
                System.out.print("");
                calc.adicao();
                break;
            case 2:

                calc.subtrair();
                break;
            case 3:

                calc.multiplicar();
                break;

            case 4:
                calc.dividir();
                break;

            case 0:
                System.exit(0);
        }

    }
}
