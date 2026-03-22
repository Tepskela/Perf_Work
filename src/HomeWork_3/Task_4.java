package HomeWork_3;

import BaseArr.commonMethods;

import java.util.Scanner;

public class Task_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Создал массив
        int[] array = commonMethods.createArray(scanner);

        // Считаю нули
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                count++;
            }
        }

        // Вывожу результат
        if (count == 0) {
            System.out.println("Нулей нет");
        }
            else {
        System.out.println("Количество элементов равных нулю: " + count);
        }
    }
}
