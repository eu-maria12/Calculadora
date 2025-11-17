public class Calculadora {
    public static int somar(int a, int b) {
        return a + b;

    }

    //EXERCÍCÍO 3
    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    //EXERCICIO 4
    public static int dobro(int numero) {
        return numero * 2;
    }

    //EXERCICO 5
    public static double calcularMedia(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    //EXERCÍCIO 6
    public static void verificarSituacao(double media) {
        if (media >= 7) {
            System.out.println("Acima da média");
        } else if (media >= 4) {
            System.out.println("Abaixo da média");
        } else {
            System.out.println("Muito abaixo da média");
        }
    }

    //EXERCÍCIO EXTRA
    public static int subtrair(int a, int b) {
        return a - b;
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }

}