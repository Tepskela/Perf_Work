package FillingMethodArr;

import java.util.Scanner;

public class Manual {
    public static void inManual(int[] array, Scanner scanner) {
        System.out.println("\nЗаполните ячейку массива:");
        for (int i = 0; i < array.length; i++) {
            System.out.print("array[" + i + "] = ");
            array[i] = scanner.nextInt();
        }
        System.out.println("Ручной ввод завершен");
    }
}
