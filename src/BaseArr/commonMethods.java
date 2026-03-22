package BaseArr;

import FillingMethodArr.Auto;
import FillingMethodArr.Manual;

import java.util.Scanner;

public class commonMethods {

        // Выбор размера
        public static int size(Scanner scanner) {
            System.out.print("Введите размер массива: ");
            int size = scanner.nextInt();
            return size;
        }

        // Выбор заполнения
        public static int choiceCompletion(Scanner scanner) {
            System.out.println("\nКак заполнить массив?");
            System.out.println("1 - Случайными числами");
            System.out.println("2 - Ввести вручную");
            int choice = scanner.nextInt();
            return choice;
        }

        // Создаю и заполняю массив
        public static int[] createArray(Scanner scanner) {
            //Размер
            int size = size(scanner);
            int[] array = new int[size];

            // Заполнение
            int choice = choiceCompletion(scanner);
            if (choice == 1) {
                Auto.fillRandom(array);
            } else {
                Manual.inManual(array, scanner);
            }

            return array;
        }
    }
