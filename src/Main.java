public class Main {

    public static void main(String[] args) {

        int num1 = Integer.parseInt(args[0]);
        String operacao = args[1];
        int num2 = Integer.parseInt(args[2]);
        double num3 = Integer.parseInt(args[0]);
        double num4 = Integer.parseInt(args[2]);


        switch (operacao){
            case "+" -> {
                System.out.println("O resultado da soma foi: "+ (num1 + num2));
            }
            case "-" -> {
                System.out.println("O resultado da subtração foi: "+ (num1 - num2));
            }
            case "x" -> {
                System.out.println("O resultado da multiplicação foi: "+ (num1 * num2));
            }
            case ":" -> {
                System.out.println("O resultado da divisão foi: "+ (num3 / num4));
            }
            case "^" -> {
                System.out.println("O resultado da exponenciação foi: "+ (Math.pow(num1,num2)));
            }


            default -> System.out.println("Operacao invalida!");
        }

    }
}
