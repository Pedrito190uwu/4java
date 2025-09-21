import java.util.Scanner;

public class Capicua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int num = sc.nextInt();

        int original = num, invertido = 0;
        while (num > 0) {
            invertido = invertido * 10 + (num % 10);
            num /= 10;
        }

        boolean capicua = (original == invertido);

        if (capicua) {
            System.out.println(original + " es capicúa ✔");
        } else {
            System.out.println(original + " no es capicúa ❌");
        }
        sc.close();
    }
}
