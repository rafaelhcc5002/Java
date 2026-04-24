public class Arraysmultidimencionais02 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3};
        int [][] matriz = new int[3][];

        matriz[0] = new int [2]; // matriz[0] aponta para o array
        matriz[1] = array; // matriz[1] aponta para o array
        matriz[2] = new int[] {1,2,3,4,5,6}; // matriz[2] aponta para o mesmo array
        int [][] matriz2 = {{1,2,3}, {4,5}, {6,7,8,9}}; // matriz2[0] aponta para o array {1,2,3}, matriz2[1] aponta para o array {4,5} e matriz2[2] aponta para o array {6,7,8,9}

        for (int[] arrayBase : matriz) {
            for (int num : arrayBase) {
                System.out.printf(num + " ");
            }
            System.out.println();
        }
    }
    
}
