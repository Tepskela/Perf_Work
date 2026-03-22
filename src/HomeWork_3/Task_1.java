package HomeWork_3;

import BaseArr.commonMethods;

import java.util.Scanner;

public class Task_1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String space = " ";

        // Создаю массив и заполняем
        int[] array = commonMethods.createArray(scanner);

        System.out.println("Прямой порядок:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + space);
        }

        System.out.println("Обратный порядок:");
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + space);
        }
    }
}
