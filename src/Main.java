import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Calculadora calculadora = new Calculadora();

        System.out.print("Digite o primeiro valor: ");
        double num1 = scan.nextDouble();
        scan.nextLine();

        System.out.println("1. SOMA");
        System.out.println("2. SUBTRAÇÃO");
        System.out.println("3. MULTIPLICAÇÃO");
        System.out.println("4. DIVISÃO");
        int acao = scan.nextInt();
        scan.nextLine();

        System.out.print("Digite o segundo valor: ");
        double num2 = scan.nextDouble();
        scan.nextLine();

        switch (acao){
            case 1:
                System.out.println("Soma: " + calculadora.soma(num1, num2));
                break;
            case 2:
                System.out.println("Subtração: " + calculadora.subtracao(num1, num2));
                break;
            case 3:
                System.out.println("Multiplicação: " + calculadora.multiplicacao(num1, num2));
                break;
            case 4:
                System.out.println("Divisão: " + calculadora.divisao(num1, num2));
                break;
        }
    }
}