package HomeWork_2;

import java.util.Scanner;

public class Task_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int i;

        while (true) {
            System.out.print("Введите целое положительное число: ");

            if (scanner.hasNextInt()) {
                i = scanner.nextInt();

                if (i > 0) {
                    break;
                } else {
                    System.out.println("Введено не положительное число");
                }
            } else {
                System.out.println("Введено не целое число");
            }
        }

        int sum = i * (i + 1) / 2;

        System.out.println("Если сложить сумму чисел от 1 до " + i + ", то получим " + sum);
    }
}
