package TaskOne;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите количество элементов массива: ");
        int n = sc.nextInt();

        Integer[] numbers = new Integer[n];

        System.out.println("Введите элементы массива:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        GenericArray<Integer> arr = new GenericArray<>(numbers);

        System.out.println("\nИсходный массив:");
        arr.print();

        arr.sort();
        System.out.println("Отсортированный массив:");
        arr.print();

        arr.reverse();
        System.out.println("Реверс массива:");
        arr.print();

        sc.close();
    }
}
