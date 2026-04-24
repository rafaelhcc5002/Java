

public class Arrays02 {
    public static void main(String[] args) {
        
        String [] nomes = new String [3];
        int [] idades = new int [3];
        boolean [] aptos = new boolean [3];
        char [] letras = new char [3];
        nomes[0] = "Sasuke";
        nomes[1] = "Naruto";
        //nomes[2] = "Goku";
        
        idades[0] = 25;
        idades[1] = 30;
        //idades[2] = 35;
    
        aptos[0] = true;
        aptos[1] = false;
        //aptos[2] = true;
        
        letras[0] = 'A';
        letras[1] = 'B';
        //letras[2] = 'C';
        


        for (int i = 0; i < nomes.length; i++) {
            System.out.printf(nomes[i]);
        }
        for (int i = 0; i < idades.length; i++) {
            System.out.printf(idades[i]);
        }
        for (int i = 0; i < aptos.length; i++) {
            System.out.printf(aptos[i]);
        }
        for (int i = 0; i < letras.length; i++) {
            System.out.printf(letras[i]);
        }

    }
    
}
