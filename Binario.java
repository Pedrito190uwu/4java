import java.util.Scanner;

public class Binario{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número positivo: ");
        int num = sc.nextInt();

        String binario = "";
        int temp = num;

        if (num == 0) binario = "0";
        else {
            while (temp > 0) {
                binario = (temp % 2) + binario;
                temp /= 2;
            }
        }

        System.out.println("Binario de " + num + " = " + binario);
                sc.close();
    }
}
