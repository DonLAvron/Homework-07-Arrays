import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("\n Задача 1");
        int[] numbers = new int [] {1, 2 , 3};
        double[] fractions = {1.57, 7.654, 9.986};
        int [] apples = {5, 17, 56, 2, 19 ,21};


        System.out.println("\n Задача 2");
        //Печатаем первый массив
        for (int index = 0; index < numbers.length; index++) {
            if (index == numbers.length - 1) {
                System.out.print(numbers[index] + "\n"); // вывод сообщения, если сработал if...
                break; // ...и выход из цикла
            }
            System.out.print(numbers[index] + ", "); //вывод сообщения внутри цикла
        }
        //Печатаем второй массив
        for (int ind = 0; ind < fractions.length; ind++) {
            if (ind == fractions.length - 1) {
                System.out.print(fractions[ind] + "\n");
                break;
            }
            System.out.print(fractions[ind] + ", ");
        }
        //Печатаем третий массив
        for (int i = 0; i < apples.length; i++) {
            if (i == apples.length - 1) {
                System.out.print(apples[i]);
                break;
            }
            System.out.print(apples[i] + ", ");
        }

        System.out.println("\n Задача 3");
        //Печатаем первый массив
        for (int index = numbers.length - 1; index >= 0; index--) {
            if (index == 0) {
                System.out.print(numbers[index] + "\n"); // вывод сообщения, если сработал if...
                break; // ...и выход из цикла
            }
            System.out.print(numbers[index] + ", "); //вывод сообщения внутри цикла
        }
        //Печатаем второй массив
        for (int ind = fractions.length - 1; ind >= 0; ind--) {
            if (ind == 0) {
                System.out.print(fractions[ind] + "\n");
                break;
            }
            System.out.print(fractions[ind] + ", ");
        }
        //Печатаем третий массив
        for (int i = apples.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(apples[i]);
                break;
            }
            System.out.print(apples[i] + ", ");
        }

        System.out.println("\n Задача 4");
        for (int index = 0; index < numbers.length; index++) {
            // Цикл для проверки
            if (numbers[index] % 2 != 0) { // Проверяем: число нечётное?
                numbers[index] = numbers[index] + 1; // Если да — прибавляем 1, делаем чётным
            }// Если число уже чётное — ничего не делаем
        }
        //Цикл для вывода. Печатаем преобразованный массив
        for (int index = 0; index < numbers.length; index++) {
            if (index == numbers.length - 1) {
                System.out.print(numbers[index]);
                break;
            }
            System.out.print(numbers[index] + ", ");
        }


    }
}