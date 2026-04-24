public class ExercicioRepeticaoBreak {
    public static void main(String[] args) {
        double valor = 50000;

        for(int parcela = 1; ; parcela++){
            double valorParcela = valor / parcela;

            if(valorParcela < 1000) {
                break;
            }

            System.out.println("Parcela " + parcela + " - R$ " + valorParcela);
            
        }
        
        
    }
}