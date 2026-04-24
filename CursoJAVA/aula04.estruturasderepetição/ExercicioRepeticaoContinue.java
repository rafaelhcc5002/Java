public class ExercicioRepeticaoContinue {
    public static void main(String[] args) {
        double valor = 50000;

        for(int parcela = (int) valor; parcela >= 1; parcela--){
            double valorParcela = valor / parcela;

            if(valorParcela < 1000) {
                continue;
            }

            System.out.println("Parcela " + parcela + " - R$ " + valorParcela);
            
        }
        
        
    }
}