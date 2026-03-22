package HomeWork_1;

import java.util.Scanner;

public class Work_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a;

        while (true) {
            System.out.print("Введите двухзначное число: ");
            a = scanner.nextInt();

            if (a >= 10 && a <= 99) {
                break;
            } else {
                System.out.println("Число должно быть двухзначным");
            }
        }

        int one = a / 10;
        int two = a % 10;
        int sum = one + two;

        System.out.println(sum);
    }
}
