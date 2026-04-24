import java.util.Scanner;

// Operador Ternário: condição ? valor_se_verdadeiro : valor_se_falso;

public class EstruturasCondicionaisOperadorTernario {
    
    public static void main(String[] args) {

        int idade;

        System.err.printf("Idade para dar a bunda: ");
        Scanner sc = new Scanner(System.in);
        idade = sc.nextInt();

        
        String categoria = (idade < 18) ? "PODE NÃO SENHOR!" : "OPA, VAI DAR A BUNDA SIM!";

        /*  if(idade < 18) {
                categoria = "PODE NÃO SENHOR!";
            } else {
                categoria = "OPA, VAI DAR A BUNDA SIM!";
            }
         */

        System.out.println("Categoria: " + categoria);

        sc.close();
    }
}
