package HomeWork_1;

import java.util.Scanner;

public class Work_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a;

        while (true) {
            System.out.print("Введите трёхзначное число: ");
            a = scanner.nextInt();

            if (a >= 100 && a <= 999) {
                break;
            } else {
                System.out.println("Число должно быть трёхзначным");
            }
        }

        int sum = (a / 100) + ((a / 10) % 10) + (a % 10);
        System.out.println("Сумма цифр числа " + a + " = " + sum);
    }
}
