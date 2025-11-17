import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void exibirMensagem() {
        System.out.println("Bem-vindo ao aprendizado de métodos em Java!");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        exibirMensagem();

        // EXERCÍCIO 2
        System.out.println("Digite o primeiro número: ");
        int n1 = input.nextInt();

        System.out.println("Digite o segundo número: ");
        int n2 = input.nextInt();

        int soma = Calculadora.somar(n1, n2);

        System.out.println("A soma é: " + soma);

        //EXERCÍCIO 3
        System.out.println("Digite um número para verificar se é par.");
        int numero = input.nextInt();

        if (Calculadora.ehPar(numero)) {
            System.out.println("O número é par.");
        } else {
            System.out.println("Onúmero é ímpar.");
        }

        // EXERCÍCÍO 4
        System.out.print("Digite um número para ver o dobro: ");
        int valor = input.nextInt();

        System.out.println("O dobro é: " + Calculadora.dobro(valor));

        //EXERCÍCIO 5
        System.out.println("Digite três notas para calcular a media: ");

        double numero1 = input.nextDouble();
        double numero2 = input.nextDouble();
        double numero3 = input.nextDouble();

        double media = Calculadora.calcularMedia(numero1, numero2, numero3);

        System.out.println("Média = " + media);
        Calculadora.verificarSituacao(media);

        //EXERCICIO EXTRA

        System.out.println("Testando métodos extras da calculadora:");

        System.out.println("Subtração (10 - 30): " + Calculadora.subtrair(10,3));
        System.out.println("Multiplicação (5 * 4): " + Calculadora.multiplicar(5,4));
        System.out.println("Divisão (20 / 5): " + Calculadora.dividir(20, 5));

        }
}