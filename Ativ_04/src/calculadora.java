public class calculadora {
    public static int som(int num1, int num2){
        return num1 + num2;
    }
    public static int sub(int num1, int num2){
        return num1 - num2;
    }
    public static int mult(int num1, int num2){
        return num1 * num2;
    }
    public static int div(int num1, int num2){
        return num1 / num2;
    }
    public static int exp(int num1, int num2){
        return (int) Math.pow(num1, num2);
    }

    public static void main(String[] args) {
        String op = args[1];
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[2]);

        switch (op) {
            case "-" -> {
                int resultado = sub(num1, num2);
                System.out.printf("O resultado da sub: %d\n", resultado);
            }case "+" -> {
                int resultado = som(num1, num2);
                System.out.printf("O resultado da soma foi: %d\n", resultado);
            }case "x" -> {
                int resultado = mult(num1, num2);
                System.out.printf("O resultado da multiplicação foi:  %d\n", resultado);
            }case ":" -> {
                int resultado = div(num1, num2);
                System.out.printf("O resultado da divisão foi: %d\n", resultado);
            }case "^" -> {
                int resultado = exp(num1, num2);
                System.out.printf("O resultado da exponenciação foi: %d\n", resultado);
            }

            default -> System.out.println("Operação inválida");
        }









    }




}
