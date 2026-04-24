

public class TiposPrimitivos {
    public static void main(String[] args) {
        //Tipos primitivos
        byte b = 100; // -128 a 127
        short s = 1000; // -32768 a 32767
        long l = 100000L; // -9.223.372.036.854.775.808 a 9.223.372.036.854.775.807

        int i = 10000; // -2.147.483.648 a 2.147.483.647
        float f = 3.14f; // 32 bits
        double d = 3.14159265358979323846; // 64 bits
        char c = 'A'; // Caracteres Unicode (16 bits)
        String str = "Olá, Mundo!"; // Classe para texto
        
        boolean bool = true; // true ou false

        int idade = 20;
        System.out.println("Hoje tenho " + idade + " anos");
    }
}
