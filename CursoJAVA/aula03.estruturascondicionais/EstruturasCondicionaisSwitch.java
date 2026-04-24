import java.util.Scanner;

public class EstruturasCondicionaisSwitch {
    public static void main(String[] args) {

        byte dia;

        System.out.printf("Digite um número de 1 a 7 para escolher um dia da semana:");
        Scanner sc = new Scanner(System.in);
        dia = sc.nextByte();

        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                System.out.println("Número inválido! Digite um número de 1 a 7.");
        }

        sc.close();
    }
}
