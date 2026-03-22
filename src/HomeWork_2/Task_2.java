package HomeWork_2;

import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Пожалуйста, введите температуру на улице: ");
        int t = scanner.nextInt();

        if (t > -20 && t <= -5) {
            System.out.println("Normal");
        } else if (t > -5) {
            System.out.println("Warm");
        } else {
            System.out.println("Cold");
        }
    }
}
