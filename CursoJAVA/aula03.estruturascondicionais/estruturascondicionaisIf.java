import java.util.Scanner;

public class estruturascondicionaisIf {

    public static void main(String[] args) {

        System.out.println("Campanha para ver quem possui idade para votar");
        
        Scanner sc = new Scanner(System.in);
        
        System.out.printf("Qual a sua idade?");
        int idade = sc.nextInt();
        
        boolean isApto = idade >= 18;
        
        if (isApto) {
            System.out.println("Você está apto para votar");
        } else {
            System.out.println("Você não está apto para votar");
        }

        sc.close();
    }
}