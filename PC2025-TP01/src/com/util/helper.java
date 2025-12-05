package com.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;

public class helper {

	// Constantes
	private static final String FORMATO_FECHA = "yyyy-MM-dd";
	private static final Pattern PATRON_EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
	private static final Pattern PATRON_TELEFONO = Pattern.compile("^\\+?[0-9]{10,15}$");
	private static final Pattern SOLO_CARACTERES = Pattern.compile("^[a-zA-Z\\s]+$");
	static Scanner scanner = new Scanner(System.in);

	// ===================== Métodos para consola =====================

	public static Number validarNumero(String valorInput) {
		if (valorInput == null || valorInput.trim().isEmpty()) {
			throw new IllegalArgumentException("La entrada no puede estar vacía.");
		}

		String input = valorInput.trim();

		try {
			// Intentar convertir a entero largo
			long valorLong = Long.parseLong(input);

			// Determinar si cabe en int o necesita long
			if (valorLong >= Integer.MIN_VALUE && valorLong <= Integer.MAX_VALUE) {
				return (int) valorLong;
			} else {
				return valorLong;
			}
		} catch (NumberFormatException e1) {
			try {
				// Intentar convertir a decimal
				double valorDouble = Double.parseDouble(input);
				return valorDouble;
			} catch (NumberFormatException e2) {
				throw new IllegalArgumentException("Error: el valor ingresado no es un número válido.");
			}
		}
	}

	public static String validarTextoIngresado(Scanner scanner, String mensaje) {
		while (true) {
			System.out.print(mensaje);
			String input = scanner.nextLine().trim();
			if (input.isEmpty()) {
				System.out.println("El campo está vacío, ingrese un texto válido.");
			} else if (!esSoloCaracteres(input)) {
				System.out.println("El texto ingresado debe contener solo caracteres.");
			} else {
				return input;
			}
		}
	}

	public static LocalDate validarFormatoFecha(Scanner scanner, String mensaje) {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern(FORMATO_FECHA);
		while (true) {
			System.out.print(mensaje);
			String fechaInput = scanner.nextLine().trim();
			if (fechaInput.isEmpty()) {
				System.out.println("La fecha no puede estar vacía.");
				continue;
			}
			try {
				return LocalDate.parse(fechaInput, formato);
			} catch (DateTimeParseException e) {
				System.out.println("Fecha no válida. Use el formato yyyy-MM-dd.");
			}
		}
	}

	public static String validarMail(Scanner scanner, String mensaje) {
		while (true) {
			System.out.print(mensaje);
			String input = scanner.nextLine().trim();
			if (input.isEmpty()) {
				System.out.println("El correo no puede estar vacío.");
			} else if (!PATRON_EMAIL.matcher(input).matches()) {
				System.out.println("Correo inválido. Intente de nuevo.");
			} else {
				return input;
			}
		}
	}

	public static int validarDni(Scanner scanner, String mensaje) {
		while (true) {
			System.out.print(mensaje);
			String input = scanner.nextLine().trim();
			if (input.length() != 9) {
				System.out.println("La longitud debe ser de 9 dígitos.");
				continue;
			}
			try {
				return Integer.parseInt(input);
			} catch (NumberFormatException e) {
				System.out.println("Formato inválido. Debe contener solo números.");
			}
		}
	}

	// ===================== Métodos para ventanas (JOptionPane)
	// =====================

	public static int validarNumIntEnVentana(String mensaje) {
		while (true) {
			String input = JOptionPane.showInputDialog(mensaje);
			if (input == null || input.trim().isEmpty()) {
				JOptionPane.showMessageDialog(null, "La entrada no puede estar vacía.");
				continue;
			}
			try {
				return Integer.parseInt(input.trim());
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(null, "Error, debe contener solo números.");
			}
		}
	}

	public static double validarNumDoubleEnVentana(String mensaje) {
		while (true) {
			String input = JOptionPane.showInputDialog(mensaje);
			if (input == null || input.trim().isEmpty()) {
				JOptionPane.showMessageDialog(null, "La entrada no puede estar vacía.");
				continue;
			}
			try {
				return Double.parseDouble(input.trim());
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(null, "Error, debe contener solo números.");
			}
		}
	}

	public static String validarTextoVentana(String mensaje) {
		while (true) {
			String input = JOptionPane.showInputDialog(mensaje);
			if (input == null || input.trim().isEmpty()) {
				JOptionPane.showMessageDialog(null, "El campo está vacío. Ingrese un valor.");
			} else if (!esSoloCaracteres(input)) {
				JOptionPane.showMessageDialog(null, "Error: solo se permiten caracteres alfabéticos.");
			} else {
				return input.trim();
			}
		}
	}

	public static LocalDate validarFormatoFechaVentana(String mensaje) {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern(FORMATO_FECHA);
		while (true) {
			String input = JOptionPane.showInputDialog(mensaje);
			if (input == null || input.trim().isEmpty()) {
				JOptionPane.showMessageDialog(null, "La entrada no puede estar vacía.");
				continue;
			}
			try {
				return LocalDate.parse(input.trim(), formato);
			} catch (DateTimeParseException e) {
				JOptionPane.showMessageDialog(null, "Fecha no válida. Use el formato yyyy-MM-dd.", "Error",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	// ===================== Métodos auxiliares =====================

	public static boolean esSoloCaracteres(String texto) {
		return SOLO_CARACTERES.matcher(texto).matches();
	}

	public static boolean esTextoVacio(String texto) {
		return texto == null || texto.trim().isEmpty();
	}

	public static boolean validarNumeroEnRango(int numero, int min, int max) {
		return numero >= min && numero <= max;
	}

	public static boolean validarFechaNoPasada(LocalDate fecha) {
		return !fecha.isBefore(LocalDate.now());
	}

	public static boolean verificarRepetidoEnArray(String[] listaElementos, String input) {
		for (String elemento : listaElementos) {
			if (input.equals(elemento))
				return true;
		}
		return false;
	}

	public static boolean validarLongitud(String texto, int min, int max) {
		return texto.length() >= min && texto.length() <= max;
	}
}
