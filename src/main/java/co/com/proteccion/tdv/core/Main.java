package co.com.proteccion.tdv.core;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Validations validations = new Validations();
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir salto de línea

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese la placa: ");
                        validarEntrada(scanner.nextLine(), validations::validatePlate, "Placa");
                        break;
                    case 2:
                        System.out.print("Ingrese el código postal: ");
                        validarEntrada(scanner.nextLine(), validations::validatePostalCode, "Código postal");
                        break;
                    case 3:
                        System.out.print("Ingrese el número de teléfono: ");
                        validarEntrada(scanner.nextLine(), validations::validatePhoneNumber, "Número de teléfono");
                        break;
                    case 4:
                        System.out.print("Ingrese el número de celular: ");
                        validarEntrada(scanner.nextLine(), validations::validateMobileNumber, "Número de celular");
                        break;
                    case 5:
                        System.out.print("Ingrese el correo electrónico: ");
                        validarEntrada(scanner.nextLine(), validations::validateEmail, "Correo electrónico");
                        break;
                    case 6:
                        System.out.print("Ingrese la fecha (dd/mm/aaaa): ");
                        validarEntrada(scanner.nextLine(), validations::validateDate, "Fecha");
                        break;
                    case 7:
                        System.out.print("Ingrese la hora en formato 24h (hh:mm:ss): ");
                        validarEntrada(scanner.nextLine(), validations::validateTime24, "Hora (24h)");
                        break;
                    case 8:
                        System.out.print("Ingrese la hora en formato 12h (hh:mm:ss AM/PM): ");
                        validarEntrada(scanner.nextLine(), validations::validateTime12, "Hora (12h)");
                        break;
                    case 9:
                        System.out.print("Ingrese la declaración de variable Java: ");
                        validarEntrada(scanner.nextLine(), validations::validateJavaVariable, "Variable Java");
                        break;
                    case 10:
                        System.out.print("Ingrese la URL: ");
                        validarEntrada(scanner.nextLine(), validations::validateUrl, "URL");
                        break;
                    case 11:
                        System.out.print("Ingrese el ISBN: ");
                        validarEntrada(scanner.nextLine(), validations::validateIsbn, "ISBN");
                        break;
                    case 12:
                        System.out.print("Ingrese el código de barras: ");
                        validarEntrada(scanner.nextLine(), validations::validateBarcode, "Código de barras");
                        break;
                    case 13:
                        System.out.print("Ingrese el nombre: ");
                        validarEntrada(scanner.nextLine(), validations::validateName, "Nombre");
                        break;
                    case 14:
                        System.out.print("Ingrese la contraseña: ");
                        validarEntrada(scanner.nextLine(), validations::validatePassword, "Contraseña");
                        break;
                    case 15:
                        System.out.print("Ingrese el ciclo for: ");
                        validarEntrada(scanner.nextLine(), validations::validateForLoop, "Ciclo for");
                        break;
                    case 16:
                        System.out.print("Ingrese el número double: ");
                        validarEntrada(scanner.nextLine(), validations::validateDouble, "Número double");
                        break;
                    case 17:
                        System.out.print("Ingrese la ley, decreto o artículo (ej. Ley 100 de 1993): ");
                        validarEntrada(scanner.nextLine(), validations::validateLaw, "Ley/Decreto/Artículo");
                        break;
                    case 18:
                        System.out.print("Ingrese la referencia en formato IEEE: ");
                        validarEntrada(scanner.nextLine(), validations::validateIEEEReference, "Referencia IEEE");
                        break;
                    case 19:
                        System.out.print("Ingrese la referencia en formato APA: ");
                        validarEntrada(scanner.nextLine(), validations::validateAPAReference, "Referencia APA");
                        break;
                    case 20:
                        System.out.print("Ingrese el precio del producto: ");
                        validarEntrada(scanner.nextLine(), validations::validatePrice, "Precio");
                        break;
                    case 21:
                        System.out.print("Ingrese una palabra o frase para buscar diptongos/hiatos: ");
                        validarEntrada(scanner.nextLine(), validations::validateDiphthongHiatus, "Diptongos/Hiatos");
                        break;
                    case 0:
                        salir = true;
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente nuevamente.\n");
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida. Ingrese un número.\n");
                scanner.next(); // limpiar entrada
            }
        }
        scanner.close();
    }

    // Método auxiliar genérico para reducir código repetido
    private static void validarEntrada(String entrada, Validator validator, String tipo) {
        if (validator.validar(entrada)) {
            System.out.printf("%s %s válido.%n%n", tipo, entrada);
        } else {
            System.out.printf("%s %s inválido.%n%n", tipo, entrada);
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Menú de Validación ===");
        System.out.println("1. Validar Placa");
        System.out.println("2. Validar Código Postal");
        System.out.println("3. Validar Número de Teléfono");
        System.out.println("4. Validar Número de Celular");
        System.out.println("5. Validar Correo Electrónico");
        System.out.println("6. Validar Fecha");
        System.out.println("7. Validar Hora (24h)");
        System.out.println("8. Validar Hora (12h)");
        System.out.println("9. Validar Variable Java");
        System.out.println("10. Validar URL");
        System.out.println("11. Validar ISBN");
        System.out.println("12. Validar Código de Barras");
        System.out.println("13. Validar Nombre");
        System.out.println("14. Validar Contraseña");
        System.out.println("15. Validar Ciclo For");
        System.out.println("16. Validar Número Double");
        System.out.println("17. Validar Ley/Decreto/Artículo");
        System.out.println("18. Validar Referencia IEEE");
        System.out.println("19. Validar Referencia APA");
        System.out.println("20. Validar Precio de Producto");
        System.out.println("21. Validar Diptongos/Hiatos");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Interfaz funcional para simplificar la validación
    @FunctionalInterface
    private interface Validator {
        boolean validar(String input);
    }
}
