import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una contraseña que incluya al menos una letra mayúscula [A-Z], un número [0-9] y un carácter especial (@, #, $, %, &): ");
        String password = scanner.nextLine();

        if (password.length() < 8 || password.length() > 16) {
            System.out.println("INVALIDA: La longitud debe ser entre 8 y 16 caracteres.");
            return;
        }

        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecialChar = false;
        boolean invalidChar = false;

        String validSpecials = "@#$%&";

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (validSpecials.indexOf(c) != -1) {
                hasSpecialChar = true;
            } else if (!Character.isLetterOrDigit(c)) {
                invalidChar = true; 
            }
        }

        if (!invalidChar && hasUppercase && hasNumber && hasSpecialChar) {
            System.out.println("VALIDA");
        } else {
            System.out.println("INVALIDA");
        }
        
        scanner.close();
    }
}
