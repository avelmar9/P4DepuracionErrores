package tema2_debug;

import java.util.Scanner;

public class MediasNotas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double suma = 0;

		System.out.print("Introduce el número de alumnos: ");
		int numAlumnos = sc.nextInt();

		for (int i = 1; i <= numAlumnos; i++) {
			double nota;
			do {
				System.out.print("Introduce la nota del alumno " + i + ": ");
				nota = sc.nextDouble();

				if (nota < 0 || nota > 10) {
					System.out.println("Error: la nota debe estar entre 0 y 10");
				}
			} while (nota < 0 || nota > 10);

			suma += nota;
		}

		double media = suma / numAlumnos;
		System.out.println("La media del grupo es: " + media);

		sc.close();
	}
}