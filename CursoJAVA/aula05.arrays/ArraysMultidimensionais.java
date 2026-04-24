/*
        0 0  0 1  0 2
        1 0  1 1  1 2
        2 0  2 1  2 2
        
        
*/
public class ArraysMultidimensionais {
    public static void main(String[] args) {
        String [][] matriz = new String [3][3];
        matriz[0][0] = "0";
        matriz[0][1] = "=";
        matriz[0][2] = "3";

        matriz[1][0] = "0";
        matriz[1][1] = "=";
        matriz[1][2] = "3";
        
        matriz[2][0] = "0";
        matriz[2][1] = "=";
        matriz[2][2] = "3";
        
        

        for (int i = 0; i < matriz.length; i++) { // matriz.length retorna a quantidade de linhas
            for (int j = 0; j < matriz[i].length; j++) { // matriz[i].length retorna a quantidade de colunas da linha i
                System.out.printf(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}
