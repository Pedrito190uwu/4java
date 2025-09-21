import java.util.Random;

public class Contraseña {
    public static void main(String[] args) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        Random rand = new Random();
        String pass = "";

        for (int i = 0; i < 8; i++) {
            int pos = rand.nextInt(caracteres.length());
            pass += caracteres.charAt(pos);
        }

        System.out.println("Contraseña generada: " + pass);
        sc.close();
    }
}
