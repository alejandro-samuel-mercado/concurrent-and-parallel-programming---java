package com.sistema.bancario;

import java.util.ArrayList;
import java.util.Scanner;

import com.util.helper;

public class Main {
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {

		ArrayList<CuentaSueldo> cuentasSueldo = new ArrayList<>();
		CuentaSueldo cuentaSueldo = new CuentaSueldo(9_000_000_000_000_000_00L, "admin-main", "Admin", "admin123", 123,
				"Claro", "", 1, 42730179, 100000.0, 5.0, "Administrador");
		cuentasSueldo.add(cuentaSueldo);

		boolean salir = false;
		do {
			System.out.println("\n----------- Sistema Bancario---------- ---");
			System.out.println("\n--- Ingrese su tipo de cuenta:  ---");
			System.out.println("1. Cuenta Administrador");
			System.out.println("2. Cuenta Cliente");
			System.out.println("3. Cuenta Empleado");
			System.out.println("4. Salir");
			System.out.println("------------------");
			String input = scanner.nextLine();
			int opcion = (int) helper.validarNumero(input);

			switch (opcion) {
			case 1:
				cuentaAdministrador(cuentasSueldo);
				break;
			case 2:
				cuentaCliente(cuentasSueldo);
				break;
			case 3:
				System.out.println("Cuenta Empleado no implementada.");
				break;
			case 4:
				System.out.println("Saliendo......");
				salir = true;
				break;
			default:
				break;
			}
		} while (!salir);

	}

	/* -------------------- ADMINISTRADOR ------------------------ */
	public static void cuentaAdministrador(ArrayList<CuentaSueldo> cuentasSueldo) {
		boolean sesionIniciada = false;
		System.out.println("\n--- Cuenta Administrador ---");
		while (!sesionIniciada) {
			System.out.println("Ingrese su nombre de usuario:");
			String usuario = scanner.nextLine();
			System.out.println("Ingrese su contraseña:");
			String contraseña = scanner.nextLine();
			boolean cuentaEncontrada = false;
			for (CuentaSueldo cuentaSueldo : cuentasSueldo) {
				if (cuentaSueldo.getNombreUsuario().equals(usuario)
						&& cuentaSueldo.getContraseña().equals(contraseña)) {
					cuentaEncontrada = true;
				}
			}

			if (cuentaEncontrada) {
				sesionIniciada = true;
				System.out.println("Sesión iniciada correctamente.");
				boolean salir = false;
				do {
					System.out.println("\n--- Menú Administrador ---");
					System.out.println("1. Ver cuentas bancarias");
					System.out.println("2. Ver cuenta bancaria");
					System.out.println("3. Crear cuenta bancaria");
					System.out.println("4. Eliminar cuenta bancaria");
					System.out.println("5. Modificar cuenta bancaria");
					System.out.println("6. Cerrar sesión");
					System.out.println("--------      --------");
					String input = scanner.nextLine();
					int opcion = (int) helper.validarNumero(input);
					switch (opcion) {
					case 1:
						verCuentas(cuentasSueldo);
						break;
					case 2:
						verCuenta(cuentasSueldo);
						break;
					case 3:
						crearCuenta(cuentasSueldo);
						break;
					case 4:
						eliminarCuenta(cuentasSueldo);
						break;
					case 5:
						// modificarCuenta(cuentasSueldo);
						break;
					case 6:
						System.out.println("Cerrando sesión...");
						salir = true;
						break;
					default:
						System.out.println("Opción inválida, intente nuevamente.");
					}
				} while (!salir);
			} else {
				System.out.println("Usuario o contraseña incorrectos, intente nuevamente.");
			}
		}
	}

	public static void verCuentas(ArrayList<CuentaSueldo> cuentasSueldo) {
		System.out.println("-------------------------");
		for (CuentaSueldo cuenta : cuentasSueldo) {
			cuenta.mostrarInformacion();
			System.out.println("-------------------------");
		}
	}

	public static void verCuenta(ArrayList<CuentaSueldo> cuentasSueldo) {
		System.out.println("Ingrese el - número de cuenta/ dni/ legajo - que desea ver:");
		String input = scanner.nextLine();
		Number numero = helper.validarNumero(input);
		long numeroCuenta = numero.longValue();
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNumeroCuenta() == numeroCuenta || cuenta.getDni() == numeroCuenta
					|| cuenta.getLegajo() == (int) numeroCuenta) {
				System.out.println("-------------------------");
				cuenta.mostrarInformacion();
				System.out.println("-------------------------");
				return;
			}
		}
		System.out.println("No se encontró una cuenta con ese número.");

	}

	public static void crearCuenta(ArrayList<CuentaSueldo> cuentasSueldo) {
		String input = "";
		long numeroCuenta;
		long CBU;
		String alias;
		String nombreUsuario;
		long dni;
		boolean existe;
		System.out.println("Ingrese el número de cuenta (debe ser un número único):");
		do {
			existe = false;
			input = scanner.nextLine();
			Number numero = helper.validarNumero(input);
			numeroCuenta = numero.longValue();
			for (CuentaSueldo cuenta : cuentasSueldo) {
				if (cuenta.getNumeroCuenta() == numeroCuenta) {
					System.out.println("El número de cuenta ya existe, por favor ingrese otro.");
					input = "";
					existe = true;
					break;
				}
			}
		} while (existe);

		System.out.println("Ingrese el CBU (18 dígitos):");

		do {
			existe = false;
			input = scanner.nextLine();
			Number cbuNumero = helper.validarNumero(input);
			CBU = cbuNumero.longValue();
			for (CuentaSueldo cuenta : cuentasSueldo) {
				if (cuenta.getCBU() == CBU) {
					System.out.println("El CBU ya existe, por favor ingrese otro.");
					input = "";
					existe = true;
					break;
				}
			}
		} while (existe);

		System.out.println("Ingrese el alias de la cuenta (opcional):");
		do {
			existe = false;
			alias = scanner.nextLine();
			for (CuentaSueldo cuenta : cuentasSueldo) {
				if (cuenta.getAlias().equals(alias)) {
					System.out.println("El alias ya existe, por favor ingrese otro.");
					alias = "";
					existe = true;
					break;
				}
			}
		} while (existe);

		do {
			existe = false;

			System.out.println("Ingrese el nombre de usuario:");
			nombreUsuario = scanner.nextLine();
			for (CuentaSueldo cuenta : cuentasSueldo) {
				if (cuenta.getNombreUsuario().equals(nombreUsuario)) {
					System.out.println("El nombre de usuario ya existe, por favor ingrese otro.");
					nombreUsuario = "";
					existe = true;
					break;
				}
			}

		} while (existe);

		System.out.println("Ingrese la contraseña:");
		String contraseña = scanner.nextLine();
		System.out.println("Ingrese el legajo (opcional):");
		input = scanner.nextLine();
		Integer legajo = null;
		if (!input.isEmpty()) {
			Number legajoNumero = helper.validarNumero(input);
			legajo = legajoNumero.intValue();
		}
		System.out.println("Ingrese la institución (opcional):");
		String institucion = scanner.nextLine();
		System.out.println("Ingrese los beneficios (opcional):");
		String beneficios = scanner.nextLine();
		System.out.println("Ingrese el DNI:");
		do {
			existe = false;
			input = scanner.nextLine();
			Number dniNumero = helper.validarNumero(input);
			dni = dniNumero.longValue();
			for (CuentaSueldo cuenta : cuentasSueldo) {
				if (cuenta.getDni() == dni) {
					System.out.println("El DNI ya existe, por favor ingrese otro.");
					input = "";
					existe = true;
					break;
				}
			}
			System.out.println("Ingrese el saldo actual:");
		} while (existe);

		input = scanner.nextLine();
		Number saldoNumero = helper.validarNumero(input);
		double saldoActual = saldoNumero.doubleValue();
		System.out.println("Ingrese el interés anual:");
		input = scanner.nextLine();
		Number interesNumero = helper.validarNumero(input);
		double interesAnual = interesNumero.doubleValue();
		System.out.println("Ingrese el tipo de cuenta:");
		String tipoCuenta = scanner.nextLine();
		if (tipoCuenta.isEmpty()) {
			tipoCuenta = "Cuenta Sueldo";
		}
		CuentaSueldo nuevaCuenta = new CuentaSueldo(CBU, alias, nombreUsuario, contraseña, legajo, institucion,
				beneficios, numeroCuenta, dni, saldoActual, interesAnual, tipoCuenta);

		cuentasSueldo.add(nuevaCuenta);
		System.out.println("-------------------------");
		System.out.println("Cuenta creada exitosamente.");
		System.out.println("-------------------------");
	}

	public static void eliminarCuenta(ArrayList<CuentaSueldo> cuentasSueldo) {
		System.out.println("Ingrese el - número de cuenta/ dni/ legajo - que desea eliminar:");
		String input = scanner.nextLine();
		Number numero = helper.validarNumero(input);
		long numeroCuenta = numero.longValue();
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNumeroCuenta() == numeroCuenta || cuenta.getDni() == numeroCuenta
					|| cuenta.getLegajo() == (int) numeroCuenta) {
				cuentasSueldo.remove(cuenta);
				System.out.println("Cuenta eliminada exitosamente.");
				return;
			}
		}
		System.out.println("No se encontró una cuenta con ese número.");
	}

	public static void modificarCuenta() {

	}

	/* -------------------- CLIENTE ------------------------ */

	public static void cuentaCliente(ArrayList<CuentaSueldo> cuentasSueldo) {
		boolean sesionIniciada = false;
		System.out.println("Bienvenido al sistema bancario. Por favor, inicie sesión como cliente.");

		String usuario;
		while (!sesionIniciada) {
			System.out.println("Ingrese su nombre de usuario:");
			usuario = scanner.nextLine();
			System.out.println("Ingrese su contraseña:");
			String contraseña = scanner.nextLine();
			boolean cuentaEncontrada = false;
			for (CuentaSueldo cuentaSueldo : cuentasSueldo) {
				if (cuentaSueldo.getNombreUsuario().equals(usuario)
						&& cuentaSueldo.getContraseña().equals(contraseña)) {
					cuentaEncontrada = true;
				}
			}

			if (cuentaEncontrada) {
				sesionIniciada = true;
				System.out.println("Sesión iniciada correctamente.");
				boolean salir = false;
				do {
					System.out.println("\n--- Menú de Acciones ---");
					System.out.println("1. Ver mi cuenta bancaria");
					System.out.println("2. Consultar saldo");
					System.out.println("3. Pagar servicio");
					System.out.println("4. Transferir por CBU");
					System.out.println("5. Transferir por alias");
					System.out.println("6. Retirar dinero");
					System.out.println("7. Depositar dinero");
					System.out.println("8. Transferencia alto monto");
					System.out.println("9. Cambiar alias");
					System.out.println("10. Cerrar sesión");
					System.out.println("--------      --------");
					String input = scanner.nextLine();
					int opcion = (int) helper.validarNumero(input);
					switch (opcion) {
					case 1:
						verMiCuenta(cuentasSueldo, usuario);
						break;
					case 2:
						verMiSaldo(cuentasSueldo, usuario);
						break;
					case 3:
						pagarServicio(cuentasSueldo, usuario);
						break;
					case 4:
						transferirPorCBU(cuentasSueldo, usuario);
						break;
					case 5:
						transferirPorAlias(cuentasSueldo, usuario);
						break;
					case 6:
						retirar(cuentasSueldo, usuario);
						break;
					case 7:
						depositar(cuentasSueldo, usuario);
						break;
					case 8:
						transferenciaAltoMonto(cuentasSueldo, usuario);
						break;
					case 9:
						cambiarAlias(cuentasSueldo, usuario);
						break;
					case 10:
						System.out.println("Cerrando sesión...");
						salir = true;
						break;
					default:
						System.out.println("Opción inválida, intente nuevamente.");
					}
				} while (!salir);
			} else {
				System.out.println("Usuario o contraseña incorrectos, intente nuevamente.");
			}
		}
	}

	public static void verMiCuenta(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				cuenta.mostrarInformacion();
				System.out.println("---");
				System.out.println("CBU: " + cuenta.getCBU());
				System.out.println("Alias: " + cuenta.getAlias());
				System.out.println("Nombre de usuario: " + cuenta.getNombreUsuario());
				System.out.println("DNI: " + cuenta.getDni());
				System.out.println("Legajo: " + cuenta.getLegajo());
				System.out.println("-----------------");
				return;
			}
		}
	}

	public static void verMiSaldo(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Saldo actual: " + cuenta.getSaldoActual());
				return;
			}
		}

	}

	public static void pagarServicio(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Ingrese el monto a pagar:");
				String input = scanner.nextLine();
				Number monto = helper.validarNumero(input);
				cuenta.retirar(monto.doubleValue());
				return;
			}
		}
	}

	public static void transferirPorCBU(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Ingrese el CBU al que desea transferir:");
				String input = scanner.nextLine();
				Number cbuNumero = helper.validarNumero(input);
				long CBU = cbuNumero.longValue();
				System.out.println("Ingrese el monto a transferir:");
				input = scanner.nextLine();
				Number montoNumero = helper.validarNumero(input);
				double monto = montoNumero.doubleValue();
				cuenta.transferir(monto, CBU);
				return;
			}
		}

	}

	public static void transferirPorAlias(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Ingrese el alias al que desea transferir:");
				String alias = scanner.nextLine();
				System.out.println("Ingrese el monto a transferir:");
				String input = scanner.nextLine();
				Number montoNumero = helper.validarNumero(input);
				double monto = montoNumero.doubleValue();
				cuenta.transferir(monto, alias);
				return;
			}
		}

	}

	public static void retirar(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Ingrese el monto a retirar:");
				String input = scanner.nextLine();
				Number montoNumero = helper.validarNumero(input);
				double monto = montoNumero.doubleValue();
				cuenta.retirar(monto);
				return;
			}
		}

	}

	public static void depositar(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Ingrese el monto a depositar:");
				String input = scanner.nextLine();
				Number montoNumero = helper.validarNumero(input);
				long monto = montoNumero.longValue();
				cuenta.depositar(monto);
				return;
			}
		}

	}

	public static void transferenciaAltoMonto(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Ingrese el monto a transferir:");
				String input = scanner.nextLine();
				Number montoNumero = helper.validarNumero(input);
				double monto = montoNumero.doubleValue();
				cuenta.transferir(monto, cuenta.getCBU());
				return;
			}
		}

	}

	public static void cambiarAlias(ArrayList<CuentaSueldo> cuentasSueldo, String usuario) {
		for (CuentaSueldo cuenta : cuentasSueldo) {
			if (cuenta.getNombreUsuario().equals(usuario)) {
				System.out.println("Ingrese el nuevo alias:");
				String nuevoAlias = scanner.nextLine();
				cuenta.cambiarAlias(nuevoAlias);
				return;
			}
		}
	}
}
