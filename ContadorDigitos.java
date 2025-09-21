import java.util.Scanner;

public class ContadorDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe un número: ");
        int num = sc.nextInt();

        int digitos = 0;
        int temp = num;
        if (num == 0) digitos = 1;
        else {
            while (temp != 0) {
                temp /= 10;
                digitos++;
            }
        }

        System.out.println("Cantidad de dígitos: " + digitos);

                sc.close();
    }
}
