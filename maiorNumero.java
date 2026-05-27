public class maiorNumero {
    public static void main(String[] args){
        //INICIO DA DECLARACAO DE VARIAVEIS
        int num1 = 69;
        int num2 = 99;
        //FIM DA DECLARACAO DE VARIAVEIS

        if (num1 > num2) {
            System.out.println("O número " + num1 + " é maior que o número " + num2);
        } else if (num2 > num1) {
            System.out.println("O número " + num2 + " é maior que o número " + num1);
        } else {
            System.out.println("Os números são iguais.");
        }
    }
}
