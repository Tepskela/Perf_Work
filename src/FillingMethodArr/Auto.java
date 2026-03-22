package FillingMethodArr;

public class Auto {
    public static void fillRandom(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 100);
        }
        System.out.println("Завершен ввод случайных числами в массив");
    }
}
