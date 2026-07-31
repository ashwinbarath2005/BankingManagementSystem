public class Validation {

    // Validate Name
    public static boolean isValidName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return name.matches("[a-zA-Z ]+");
    }

    // Validate Age
    public static boolean isValidAge(int age) {

        return age >= 18 && age <= 100;
    }

    // Validate Phone Number
    public static boolean isValidPhone(String phone) {

        return phone.matches("\\d{10}");
    }

    // Validate PIN
    public static boolean isValidPin(int pin) {

        return pin >= 1000 && pin <= 9999;
    }

    // Validate Amount
    public static boolean isValidAmount(double amount) {

        return amount > 0;
    }

}