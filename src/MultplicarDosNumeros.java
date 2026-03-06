import java.util.Scanner;

//Multiplicar dos números sin usar el símbolo de multiplicación.


public class MultplicarDosNumeros {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese 2 numeros, para multiplicar: ");

        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int resultado = 0;

        System.out.println("Números ingresados son los siguientes: " + num1 + " y " + num2);

        boolean negativos = false;
        if (num1 < 0 && num2 > 0 || num1 > 0 && num2 < 0) {
            negativos = true;
        }

        num1 = Math.abs(num1);
        num2 = Math.abs(num2);

        for (int i = 0; i < num2; i++){
            resultado += num1;
        }

        if (negativos) {
            resultado = -resultado;
        }

        System.out.println("El resultado es: " + resultado);

    }
}
