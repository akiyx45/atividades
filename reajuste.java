public class reajuste {
    public static void main(String[] args) {
        //INICIO DA DECLARACAO DE VARIAVEIS
        double saldo = 550;
        //FIM DA DECLARACAO DE VARIAVEIS

        double reajuste = saldo * 0.01;
        double sldcomreaj = saldo + reajuste;
        
        System.out.println("O reajuste é: " + reajuste);
        System.out.println("O saldo com o reajuste é: " + sldcomreaj);
    }
}
