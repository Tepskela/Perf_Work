package HomeWork_3;

import BaseArr.commonMethods;

import java.util.Scanner;

public class Task_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Создал
        int[] array = commonMethods.createArray(scanner);


        boolean isIncreasing = true;

        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] >= array[i + 1]) {
                isIncreasing = false;
                break;
            }
        }

        if (isIncreasing) {
            System.out.println("Массив идет по возрастанию");
        } else {
            System.out.println("Массив НЕ возрастает");
        }
    }
}
