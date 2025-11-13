package co.com.proteccion.tdv.core;

public class Validations {

    public boolean validatePlate(String plate) {
        return Regex.PLATE_PATTERN.matcher(plate).matches();
    }

    public boolean validatePostalCode(String postalCode) {
        return Regex.POSTAL_CODE_PATTERN.matcher(postalCode).matches();
    }

    public boolean validatePhoneNumber(String phoneNumber) {
        return Regex.PHONE_NUMBER_PATTERN.matcher(phoneNumber).matches();
    }

    public boolean validateMobileNumber(String mobileNumber) {
        return Regex.MOBILE_NUMBER_PATTERN.matcher(mobileNumber).matches();
    }

    public boolean validateEmail(String email) {
        return Regex.EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean validateDate(String date) {
        return Regex.DATE_PATTERN.matcher(date).matches();
    }

    // Hora en formato 24h (hh:mm:ss)
    public boolean validateTime24(String time) {
        return Regex.TIME_24_PATTERN.matcher(time).matches();
    }

    // Hora en formato 12h (hh:mm:ss AM/PM)
    public boolean validateTime12(String time) {
        return Regex.TIME_12_PATTERN.matcher(time).matches();
    }

    public boolean validateJavaVariable(String javaVariable) {
        return Regex.JAVA_VARIABLE_PATTERN.matcher(javaVariable).matches();
    }

    public boolean validateUrl(String url) {
        return Regex.URL_PATTERN.matcher(url).matches();
    }

    public boolean validateIsbn(String isbn) {
        return Regex.ISBN_PATTERN.matcher(isbn).matches();
    }

    public boolean validateBarcode(String barcode) {
        return Regex.BARCODE_PATTERN.matcher(barcode).matches();
    }

    public boolean validateName(String name) {
        return Regex.NAME_PATTERN.matcher(name).matches();
    }

    public boolean validatePassword(String password) {
        return Regex.PASSWORD_PATTERN.matcher(password).matches();
    }

    public boolean validateForLoop(String forLoop) {
        return Regex.FOR_LOOP_PATTERN.matcher(forLoop).matches();
    }

    public boolean validateDouble(String doubleNumber) {
        return Regex.DOUBLE_PATTERN.matcher(doubleNumber).matches();
    }

    // Leyes, decretos y artículos en Colombia
    public boolean validateLaw(String law) {
        return Regex.LAW_PATTERN.matcher(law).matches();
    }

    // Referencia IEEE
    public boolean validateIEEEReference(String reference) {
        return Regex.IEEE_REFERENCE_PATTERN.matcher(reference).matches();
    }

    // Referencia APA
    public boolean validateAPAReference(String reference) {
        return Regex.APA_REFERENCE_PATTERN.matcher(reference).matches();
    }

    // Precios de productos
    public boolean validatePrice(String price) {
        return Regex.PRICE_PATTERN.matcher(price).matches();
    }

    // Diptongos e hiatos (usa find en lugar de matches)
    public boolean validateDiphthongHiatus(String text) {
        return Regex.DIPHTHONG_HIATUS_PATTERN.matcher(text).find();
    }

}
