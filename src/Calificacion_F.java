
package proyecto1_clase3;

import java.util.Scanner;

public class Calificacion_F {

    public static void main(String[] args) {

        String alumno;
        double nota1, nota2, nota3, cf;

        Scanner lectura = new Scanner(System.in);

        System.out.print("Ingrese el nombre del alumno: ");
        alumno = lectura.nextLine();

        System.out.print("Ingrese la nota1: ");
        nota1 = lectura.nextDouble();

        System.out.print("Ingrese la nota2: ");
        nota2 = lectura.nextDouble();

        System.out.print("Ingrese la nota3: ");
        nota3 = lectura.nextDouble();

        cf = (nota1 + nota2 + nota3) / 3;

        System.out.println("Alumno: " + alumno);
        System.out.println("El promedio final es: " + cf);
    }
}
