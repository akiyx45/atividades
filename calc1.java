public class calc1 {
    public static void main(String[] args) {
        //INICIO DA DECLARACAO DE VARIAVEIS
        double num1m1 = 8;
        double num2m1 = 9;
        double num3m1 = 7;
        double num1m2 = 4;
        double num2m2 = 5;
        double num3m2 = 6;
        //FIM DA DECLARACAO DE VARIAVEIS

        double media1 = (num1m1 + num2m1 + num3m1) / 3;
        double media2 = (num1m2 + num2m2 + num3m2) / 3;
        double media3 = (media1 + media2) / 2;
        double somaMedias = (media1 + media2);

        System.out.println("A média dos números 8, 9 e 7 é: " + media1);
        System.out.println("A média dos números 4, 5 e 6 é: " + media2);
        System.out.println("A soma das duas médias é: " + somaMedias);
        System.out.println("A média das médias é: " + media3);
    }
}
