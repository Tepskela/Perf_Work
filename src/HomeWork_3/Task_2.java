package HomeWork_3;

import BaseArr.commonMethods;
import FillingMethodArr.Auto;
import FillingMethodArr.Manual;

import java.util.Scanner;

public class Task_2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Создаю массмив и заполняю его
        int[] array = commonMethods.createArray(scanner);

        int min = array[0];
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
            if (array[i] > max) {
                max = array[i];
            }
        }

        System.out.println("Минимальный элемент: " + min);
        System.out.println("Максимальный элемент: " + max);
    }
}
