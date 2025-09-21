import java.util.Scanner;

public class AnalisisTexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe una frase: ");
        String frase = sc.nextLine();

        int letras = 0, espacios = 0;
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') {
                espacios++;
            } else {
                letras++;
            }
        }

        String[] palabras = frase.trim().split("\\s+");

        System.out.println("Palabras: " + palabras.length);
        System.out.println("Letras: " + letras);
        System.out.println("Espacios: " + espacios);
        sc.close();
    }
}
