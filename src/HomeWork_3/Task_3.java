package HomeWork_3;

import BaseArr.commonMethods;

import java.util.Scanner;

public class Task_3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] array = commonMethods.createArray(scanner);

        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[minIndex]) {
                minIndex = i;
            }
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }

        System.out.println("Индекс минимального: " + minIndex); // TODO: написать потом что лежит в индексе
        System.out.println("Индекс максимального: " + maxIndex); // TODO: написать потом что лежит в индексе

        scanner.close();
    }
}
