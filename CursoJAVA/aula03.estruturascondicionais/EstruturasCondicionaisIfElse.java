import java.util.Scanner;

public class EstruturasCondicionaisIfElse {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Fase da Vida ===");

        

            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();

            if (idade < 0 || idade > 120) {
                System.err.println("Erro: Idade inválida!");
            } else if (idade <= 12) {
                System.out.println("Categoria: Infantil");
            } else if (idade < 18) {
                System.out.println("Categoria: Juvenil");
            } else if (idade < 60) {
                System.out.println("Categoria: Adulto");
            } else {
                System.out.println("Categoria: Idoso");
            }
        

        System.out.println("Programa encerrado.");
        sc.close();
    }
}