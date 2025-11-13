package co.com.proteccion.tdv.core;

import java.util.regex.Pattern;

public class Regex {

    // Placas de carros en Colombia
    public static final Pattern PLATE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$|^[A-Z]{3}\\d{2}[A-Z]$|^[R|S]\\d{5}$");

    // Códigos postales de Medellín (formato: 050XXX)
    public static final Pattern POSTAL_CODE_PATTERN = Pattern.compile("^050\\d{3}$");

    // Números telefónicos fijos de Medellín (formato: 604XXXXXXX)
    public static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile("^604[2-9]\\d{6}$");

    // Números de celular de Colombia (formato: 3XXXXXXXXX)
    public static final Pattern MOBILE_NUMBER_PATTERN = Pattern.compile("^(30[0-5]|31\\d|32[0-4]|35[0-1])\\d{7}$");

    // Correos electrónicos
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    // Fecha en formato dd/mm/aaaa
    public static final Pattern DATE_PATTERN = Pattern.compile("^([0-2][0-9]|(3)[0-1])/(0[1-9]|1[0-2])/(\\d{4})$");

    // Hora en formato 24h (hh:mm:ss)
    public static final Pattern TIME_24_PATTERN = Pattern.compile("^([01]?[0-9]|2[0-3]):([0-5]?[0-9]):([0-5]?[0-9])$");

    // Hora en formato 12h (hh:mm:ss AM/PM)
    public static final Pattern TIME_12_PATTERN = Pattern
            .compile("^(0[1-9]|1[0-2]):([0-5][0-9]):([0-5][0-9])\\s?(AM|PM)$", Pattern.CASE_INSENSITIVE);

    // Declaración de variable en Java
    public static final Pattern JAVA_VARIABLE_PATTERN = Pattern
            .compile("^(int|float|double|char|String|boolean)\\s+\\w+\\s*=\\s*[^;]+;$");

    // URL
    public static final Pattern URL_PATTERN = Pattern.compile("^(https?|ftp)://[\\w\\.-]+(:\\d+)?(/[\\w\\.-]*)*/?$");

    // Código ISBN (ISBN-10 o ISBN-13)
    public static final Pattern ISBN_PATTERN = Pattern.compile("^(97(8|9))?\\d{9}(\\d|X)$");

    // Código de barras en Colombia (13 dígitos)
    public static final Pattern BARCODE_PATTERN = Pattern.compile("^\\d{13}$");

    // Nombres y apellidos con tildes y ñ
    public static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-zÁÉÍÓÚáéíóúÑñ]+(\\s[A-Za-zÁÉÍÓÚáéíóúÑñ]+)*$");

    // Contraseña segura
    public static final Pattern PASSWORD_PATTERN = Pattern
            .compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");

    // Estructura de un ciclo for en Java
    public static final Pattern FOR_LOOP_PATTERN = Pattern
            .compile("^for\\s*\\(\\s*\\w+\\s*=\\s*\\d+\\s*;\\s*\\w+\\s*<\\s*\\w+\\s*;\\s*\\w+\\+\\+\\s*\\)$");

    // Número double
    public static final Pattern DOUBLE_PATTERN = Pattern.compile("^[+-]?\\d*\\.\\d+$");

    // Leyes, decretos y artículos en Colombia (ej. Ley 100 de 1993, Decreto 1295 de
    // 1994)
    public static final Pattern LAW_PATTERN = Pattern.compile("^(Ley|Decreto|Artículo)\\s+\\d+\\s+de\\s+\\d{4}$",
            Pattern.CASE_INSENSITIVE);

    // Referencias en normas IEEE (ej. [1] Autor, “Título,” Revista, vol. X, no. Y,
    // pp. Z, año.)
    public static final Pattern IEEE_REFERENCE_PATTERN = Pattern.compile(
            "^\\[\\d+\\]\\s+[A-ZÁÉÍÓÚÑ][A-Za-zÁÉÍÓÚáéíóúÑñ\\.,\\s]+“[^”]+,”\\s+[A-Za-zÁÉÍÓÚáéíóúÑñ\\s\\.]+,\\s+vol\\.\\s*\\d+,\\s+no\\.\\s*\\d+,\\s+pp\\.\\s*\\d+\\-\\d+,\\s*\\d{4}\\.$",
            Pattern.CASE_INSENSITIVE);

    // Referencias en normas APA (ej. Autor, A. A. (Año). Título del libro.
    // Editorial.)
    public static final Pattern APA_REFERENCE_PATTERN = Pattern.compile(
            "^[A-Z][a-zA-ZÁÉÍÓÚáéíóúÑñ\\s]+,\\s+[A-Z]\\.\\s*\\([0-9]{4}\\)\\.\\s+.+\\.\\s+[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+\\.$");

    // Precios de productos (ej. $1.000,00 o 1000.50)
    public static final Pattern PRICE_PATTERN = Pattern
            .compile("^\\$?\\d{1,3}(\\.\\d{3})*(,\\d{2})?$|^\\$?\\d+(\\.\\d{2})?$");

    // Diptongos e hiatos (para detección dentro de palabras)
    public static final Pattern DIPHTHONG_HIATUS_PATTERN = Pattern
            .compile("(ai|au|ei|eu|oi|ou|ia|ie|io|ua|ue|uo|uí|uó|ía|íe|ío|úa|úe|úo)", Pattern.CASE_INSENSITIVE);
}
