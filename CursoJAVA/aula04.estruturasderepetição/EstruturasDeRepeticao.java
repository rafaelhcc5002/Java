
public class EstruturasDeRepeticao {
    
    // while, do-while e for

    public static void main(String[] args) {
        //while
        int contador = 0;
        System.out.printf("Contador: ");
        while (contador <= 10) {
            System.out.printf("%d ", contador);
            contador++;
        }

        //do-while
        int contador2 = 0;
        System.out.printf("\nContador2: ");
        do {
            System.out.printf("%d ", contador2);
            contador2++;
        } while (contador2 <= 10);

        //for
        int multi=0;
        int soma=0;
        System.out.printf("\nContador3: ");
        for (int i = 0; i <= 10; i++) {
            System.out.printf("%d ", i);
        }
        System.out.printf("\nContadorSomado: ");
        for (int i = 0; i <= 10; i++) {
            multi = i * 5;
            System.out.printf("%d ", multi);
           soma= soma + multi;
            
        }
        System.out.printf("\nSoma: %d ", soma);
    }
}