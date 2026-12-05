package ru.itis.inf601.lab1_13;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.lang.ArithmeticException;

public class TestInputException {
    public static void main(String[] args) {

        System.out.println("Деление двух целых чисел");
        boolean goodInput = false;
        while (!goodInput) {
            try { // блок в котором пытаемся выполнить критический код
                Scanner scanner = new Scanner(System.in);

                System.out.println("Введите два целых числа:");
                int a = scanner.nextInt();
                int b = scanner.nextInt();

                System.out.println("результат деления a/b = " + (a / b));
                goodInput = true;
            } catch (InputMismatchException e) { // блок перехвата ошибки, исключения (exception)
                System.out.println("Не смогли распознать числа, повторите ввод");
            } catch (ArithmeticException e) { // блок перехвата ошибки, исключения (exception)
                System.out.println("Деление на ноль, повторите ввод");
            }
        }

    }
}
