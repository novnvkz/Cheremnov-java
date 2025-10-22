import java.util.Scanner;

 /*Написать программу, которая принимает на вход два целых числа (a и b) и совершает с ними следующие действия:
- сравнивает эти два числа и возвращает результат сравнения путем вывода в консоль одного из вариантов: "a > b", "a < b" или "a = b";
- совершает с этими числами операции сложения, вычитания, деления и умножения и результат выводит в консоль.*/

public class NumOperations {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
                        
                        // Получаем на вход числа а и б
        System.out.print("Введите число a: ");
        int num1 = sc.nextInt();
        System.out.print("Введите число b: ");
        int num2 = sc.nextInt();
        sc.close();

                        // Сравнение чисел
        if (num1 > num2) {
            System.out.println("a > b");
        } else if (num1 < num2) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

                        // Арифметические операции
        System.out.println("Сумма: " + (num1 + num2));
        System.out.println("Разность: " + (num1 - num2));
        System.out.println("Произведение: " + (num1 * num2));

                         // Проверка деления на ноль
        if (num2 != 0) {
            System.out.println("Частное: " + ((double) num1 / num2));
        } else {
            System.out.println("Делить на ноль нельзя...");
        }
    }
}