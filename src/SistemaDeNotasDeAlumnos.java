//Crear un sistema de reportes de notas de los alumnos:

/*Pedir 20 notas finales de alumnos en una escala de 1 a 7, manejar decimales en las notas (double).
Mostrar el promedio de las notas mayores a 5, promedio de notas inferiores a 4 y la cantidad de notas 1, ademas mostrar el promedio total.
Ayuda: usar un bucle for que itere hasta 20 (notas) y dentro del ciclo pedir las notas una a una para realizar los cálculos (contadores, sumas).

Opcional: si una de las notas ingresadas es 0 debe salirse del ciclo for y mostrar un mensaje de error finalizando el programa.*/

import java.util.Scanner;

public class SistemaDeNotasDeAlumnos {
    public static void main(String[] args) {

        // Scanner para leer datos ingresados por teclado
        Scanner scanner = new Scanner(System.in);

        // Variable donde se guardará cada nota ingresada
        double nota;

        // Acumuladores para calcular sumas
        double sumaTotal = 0;
        double sumaMayor5 = 0;
        double sumaMenor4 = 0;

        // Contadores para registrar cantidades
        int contadorMayor5 = 0;
        int contadorMenor4 = 0;
        int contadorNotasUno = 0;
        int contadorTotal = 0;

        // Bucle que se ejecuta hasta 20 veces (una por cada alumno)
        for (int i = 1; i <= 20; i++) {

            // Solicita al usuario que ingrese la nota del alumno
            System.out.print("Ingrese la nota del alumno " + i + ": ");
            nota = scanner.nextDouble();

            // Si se ingresa 0 se considera un error y se corta el programa
            if (nota == 0) {
                System.out.println("Error! Se ingresó una nota invalida");
                break;
            }

            // Se suma la nota al total para luego calcular el promedio general
            sumaTotal += nota; //esto es lo mismo que: sumaTotal = sumaTotal + nota
            contadorTotal++;

            // Si la nota es mayor a 5 se acumula para su promedio
            if (nota > 5) {
                sumaMayor5 += nota;
                contadorMayor5++;
            }

            // Si la nota es menor a 4 se acumula para su promedio
            if (nota < 4) {
                sumaMenor4 += nota;
                contadorMenor4++;
            }

            // Si la nota es exactamente 1 se incrementa el contador
            if (nota == 1) {
                contadorNotasUno++;
            }
        }

        // Cálculo y muestra del promedio de notas mayores a 5
        // Se valida que exista al menos una para evitar división por cero
        if (contadorMayor5 > 0) {
            System.out.println("Promedio mayores a 5: " + (sumaMayor5 / contadorMayor5));
        }

        // Cálculo y muestra del promedio de notas menores a 4
        if (contadorMenor4 > 0) {
            System.out.println("Promedio menores a 4: " + (sumaMenor4 / contadorMenor4));
        }

        // Cálculo y muestra del promedio total de notas ingresadas
        if (contadorTotal > 0) {
            System.out.println("Promedio total: " + (sumaTotal / contadorTotal));
        }

        // Muestra la cantidad de notas iguales a 1
        System.out.println("Cantidad de notas 1: " + contadorNotasUno);

        // Cierre del scanner
        scanner.close();
    }
}
