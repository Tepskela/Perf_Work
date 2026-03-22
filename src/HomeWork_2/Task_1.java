package HomeWork_2;

import java.util.Scanner;

public class Task_1 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Ввести число: ");
            int a = scanner.nextInt();

            if (a % 2 == 0) {
                System.out.println("Число " + a + " - чётное");
            } else {
                System.out.println("Число " + a + " - нечётное");
            }
        }
    }


