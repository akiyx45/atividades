public class comparaNum {
    public static void main(String[] args){
        //INICIO DA DECLARACAO DE VARIAVEIS
        int num1 = 10;
        int num2 = 11;
        //FIM DA DECLARACAO DE VARIAVEIS

        if (num1 > num2) {
            System.out.println("Os números são diferentes. O número maior é: " + num1 + " e o número menor é: " + num2);
        } else if (num2 > num1) {
            System.out.println("Os números são diferentes. O número maior é: " + num2 + " e o número menor é: " + num1);
        } else {
            System.out.println("Os números são iguais.");
        }
    }
}
