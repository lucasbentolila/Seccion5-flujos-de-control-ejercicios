import java.util.Scanner;

public class CalcularNumeroMenorDeMultiplesValores {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int cantidad;
        int numero;
        int menor = 0;

        //Pedir cantidad de numeros a ingresar
        System.out.print("Ingrese la cantidad de numeros a comparar (minimo 10 numeros): ");
        cantidad = scanner.nextInt();

        if (cantidad < 10) {
            System.out.println("Error! Debe ingresar al menos 10 numeros");
        }else {

            for (int i = 1; i <= cantidad; i++) {

                System.out.print("Ingrese el numero " + i + ": ");
                numero = scanner.nextInt();

                //Primer numero se guarda como menor
                if (i == 1) {
                    menor = numero;
                }

                //Comparacion para encontrar el menor
                if (numero < menor){
                    menor = numero;
                }
            }
            System.out.println("El numero menor es: " + menor);

            if (menor < 10){
                System.out.println("El numero menor es menor que 10!");
            }else {
                System.out.println("El numero menor es igual o mayor que 10!");
            }
        }
        scanner.close();
    }
}
