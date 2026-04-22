package Busmanagement;

class InputValidator {
    public static boolean isValidPhone(String phone) {
        return phone.matches("^078|079\\d{7}$");
    }
}