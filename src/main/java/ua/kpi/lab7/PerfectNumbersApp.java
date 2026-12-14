package ua.kpi.lab7;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PerfectNumbersApp {

    public static boolean isPerfect(int number) {
        if (number < 2) {
            return false;
        }
        int sum = 1;
        int limit = (int) Math.sqrt(number);
        for (int i = 2; i <= limit; i++) {
            if (number % i == 0) {
                sum += i;
                int pair = number / i;
                if (pair != i) {
                    sum += pair;
                }
            }
        }
        return sum == number;
    }

    public static List<Integer> findPerfectNumbers(int max) {
        List<Integer> result = new ArrayList<>();
        for (int n = 2; n <= max; n++) {
            if (isPerfect(n)) {
                result.add(n);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.print("Введіть верхню межу діапазону (позитивне ціле число): ");

        try {
            int max = Integer.parseInt(scanner.nextLine().trim());
            if (max < 1) {
                System.out.println("Число повинно бути позитивним (>= 1).");
                return;
            }
            List<Integer> perfectNumbers = findPerfectNumbers(max);
            System.out.println("Досконалі числа в діапазоні від 1 до " + max + ": " + perfectNumbers);
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введено некоректне ціле число.");
        }
    }
}
