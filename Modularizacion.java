package Modularizacion;

import java.util.Random; //Se uso la importacion random para el juego de adivinanzas
import java.util.Scanner; //para importacion//
public class Modularizacion {
	
	public static int leerEntero(Scanner sn, String mensaje) { // Es un metodo accesible desde culauier otra clase y devuelve un entero
		while (true) {
			try {
				System.out.print(mensaje);
				return Integer.parseInt(sn.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("❌ Error: Debe ingresar un número entero válido.");
			} // se pide un numero y si no se ingresa lo que se pide al usuario, se repite hasta que el usuario ingrese el dato solicitado
		}
	}
	public static double leerDouble(Scanner sn, String mensaje) { //metodo en el que se pide un valor numerico, se devuelve un dato decimal
		while (true) {
			try {
				System.out.print(mensaje);
				return Double.parseDouble(sn.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("❌ Error: Debe ingresar un valor numérico.");
			}
		}
	}
	// CALCULADORA BÁSICA
	// Se solicitan 2 numeros, y luego se pregunta que operacion deseas realizar, ya sea suma, resta, multiplicacion o division; en caso de la division da la alerta de error si se divide entre cero
	public static void ejecutarCalculadora(Scanner sn) {
		System.out.println("\n--- Calculadora Básica ---");
		double n1 = leerDouble(sn, "Primer número: ");
		double n2 = leerDouble(sn, "Segundo número: ");
		System.out.println("Elija: 1. Suma | 2. Resta | 3. Multiplicación | 4. División");
		int op = leerEntero(sn, "Opción: ");

		switch (op) {
		case 1 -> System.out.println("Resultado: " + (n1 + n2));
		case 2 -> System.out.println("Resultado: " + (n1 - n2));
		case 3 -> System.out.println("Resultado: " + (n1 * n2));
		case 4 -> {
			if (n2 != 0)
				System.out.println("Resultado: " + (n1 / n2));
			else
				System.out.println("❌ Error: No se puede dividir entre cero.");
		}
		default -> System.out.println("Opción no válida.");
		}
	}

	// VALIDACIÓN DE CONTRASEÑA
	// Se solicit al usuario ingresar su contraseña, para poder conceder el acceso, 
	public static void validarPassword(Scanner sn) {
		String password;
		do {
			System.out.print("admin: ");
			System.out.print("Ingrese la contraseña: ");
			password = sn.nextLine();
			if (!password.equals("1234"))
				System.out.println("❌ Incorrecta.");
		} while (!password.equals("1234"));
		System.out.println("✅ Acceso concedido.");
	}

	// NÚMEROS PRIMOS
	//Se solicita un numero, con Math se analiza si es primo
	public static boolean esPrimo(int n) {
		if (n <= 1)
			return false;
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (n % i == 0)
				return false;
		}
		return true;
	}

	// SUMA DE NÚMEROS PARES
	// pide una serie de numeros, cuando infresamos cero se suman todos los numeros ingresados y se cierra el programa.
	public static void sumarPares(Scanner sn) {
		int suma = 0, n;
		System.out.println("Ingrese números (0 para terminar):");
		while (true) {
			n = leerEntero(sn, "> ");
			if (n == 0)
				break;
			if (n % 2 == 0)
				suma += n;
		}
		System.out.println("Suma total de pares: " + suma);
	}

	// CONVERSIÓN DE TEMPERATURA
	// Pide al usuario ingresar grados en celsius o fahrenheit, y luego lo convierte 
	public static void convertirTemperatura(Scanner sn) {
		System.out.println("1. Celsius a Fahrenheit\n2. Fahrenheit a Celsius");
		int op = leerEntero(sn, "Opción: ");
		double temp = leerDouble(sn, "Grados: ");
		if (op == 1)
			System.out.println("Fahrenheit: " + ((temp * 9 / 5) + 32));
		else if (op == 2)
			System.out.println("Celsius: " + ((temp - 32) * 5 / 9));
		else
			System.out.println("Opción no válida.");
	}

	// CONTADOR DE VOCALES
	// Se calcula las vocales que contiene cada palabra ingresada por el usuario
	public static int contarVocales(String cadena) {
		int contador = 0;
		String v = "aeiouAEIOU";
		for (char c : cadena.toCharArray()) {
			if (v.indexOf(c) != -1)
				contador++;
		}
		return contador;
	}

	// CÁLCULO DE FACTORIAL
	// Calcula el faactorial de cada numero ingresado, excepto negativos.
	public static void ejecutarFactorial(Scanner sn) {
		int n = leerEntero(sn, "Número para factorial: ");
		if (n < 0)
			System.out.println("❌ No se puede calcular de negativos.");
		else {
			long factual = 1;
			for (int i = 1; i <= n; i++)
				factual *= i;
			System.out.println("Factorial: " + factual);
		}
	}

	// JUEGO DE ADIVINANZA
	// Cuenado ejecutamos pide al usuario ingresar un numero del 1 al 100; luego nos indica si estamos cerda de encontrar el numero aletorio que se genera, cuando cretamos nos sale el mensaje de Felicidades, Acerto
	public static void juegoAdivinar(Scanner sn) {
		int aleatorio = new Random().nextInt(100) + 1;
		int intento;
		System.out.println("Adivine el número entre 1 y 100.");
		do {
			intento = leerEntero(sn, "Su intento: ");
			if (intento < aleatorio)
				System.out.println("Es Mayor.");
			else if (intento > aleatorio)
				System.out.println("Es Menor.");
		} while (intento != aleatorio);
		System.out.println("⭐ ¡Felicidades! Acertó.");
	}

	// PASO POR REFERENCIA 
	// Guardamos un dato en un lugar seguro, luego guardamos en A, el dato de B; luego con un array intercambiamos los datos.
	public static void simularPasoReferencia() {
		int[] valores = { 10, 50 }; // valores[0] = num1, valores[1] = num2
		System.out.println("Antes: A=" + valores[0] + ", B=" + valores[1]);
		intercambiar(valores);
		System.out.println("Después: A=" + valores[0] + ", B=" + valores[1]);
	}

	public static void intercambiar(int[] arr) {
		int temp = arr[0];
		arr[0] = arr[1];
		arr[1] = temp;
	}

	// TABLA DE MULTIPLICAR
	// Gera la tabla de multiplicar del numero ingresado por el usuario; realiza las operaciones del 1 al 10.
	public static void generarTabla(Scanner sn) {
		int n = leerEntero(sn, "Tabla del número: ");
		for (int i = 1; i <= 10; i++) {
			System.out.println(n + " x " + i + " = " + (n * i));
		}
	}

	// MÉTODO MAIN
	// Es donde se empieza a ejecutar el programa, es aqui donde los metodos antes descritos se ejecutan uno a uno segun la opcion elegida por el usuario
	public static void main(String[] args) {
		Scanner sn = new Scanner(System.in);
		int opcion;

		do {
			System.out.println("\n--- 🛠 LABORATORIO MODULARIZADO ---");
			System.out.println("1. Calculadora  | 2. Contraseña | 3. Primos");
			System.out.println("4. Suma Pares   | 5. Temperatura| 6. Vocales");
			System.out.println("7. Factorial    | 8. Adivinanza | 9. Intercambio");
			System.out.println("10. Tablas      | 0. SALIR");

			opcion = leerEntero(sn, "Seleccione ejercicio: ");

			switch (opcion) {
			case 1 -> ejecutarCalculadora(sn);
			case 2 -> validarPassword(sn);
			case 3 -> {
				int n = leerEntero(sn, "Número: ");
				System.out.println(esPrimo(n) ? "Es Primo." : "No es Primo.");
			}
			case 4 -> sumarPares(sn);
			case 5 -> convertirTemperatura(sn);
			case 6 -> {
				System.out.print("Cadena: ");
				String cad = sn.nextLine();
				System.out.println("Vocales: " + contarVocales(cad));
			}
			case 7 -> ejecutarFactorial(sn);
			case 8 -> juegoAdivinar(sn);
			case 9 -> simularPasoReferencia();
			case 10 -> generarTabla(sn);
			case 0 -> System.out.println("Finalizando programa...");
			default -> System.out.println("Opción inválida.");
			}

			if (opcion != 0) {
				System.out.println("\nPresione Enter para continuar...");
				sn.nextLine();
			}

		} while (opcion != 0);

		sn.close();
	}
}