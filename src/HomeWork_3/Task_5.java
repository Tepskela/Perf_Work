package HomeWork_3;

import BaseArr.commonMethods;

import java.util.Scanner;

public class Task_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String space = " ";

        // Создал массив, заполнил
        int[] array = commonMethods.createArray(scanner);

        // Меняем местами
        for (int i = 0; i < array.length / 2; i++) {
            int replacement = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = replacement;
        }

        System.out.println("Массив заменен: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + space);
        }
    }
}
