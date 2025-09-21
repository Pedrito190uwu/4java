import java.util.Scanner;

public class NumeroPerfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int num = sc.nextInt();

        int suma = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                suma += i;
            }
        }

        boolean perfecto = (suma == num);

        if (perfecto) {
            System.out.println(num + " es un número perfecto ✔");
        } else {
            System.out.println(num + " no es perfecto ❌");
        }
        sc.close();
    }
}
