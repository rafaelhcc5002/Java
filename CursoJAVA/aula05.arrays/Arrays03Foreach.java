public class Arrays03Foreach {
    public static void main(String[] args) {
        int [] idades = new int [5];
        int[] idades2 = {30, 25, 40, 35, 28};
        int [] idades3 = new int [] {30, 25, 40, 35, 28};

        for (int i = 0; i < idades3.length; i++) {
            System.out.println(idades3[i]);
        }

        System.out.printf("\nFOREACH\n");

        for (int j : idades3) {
            System.out.println(j);
        }
    }
    
}
