import java.util.Scanner;


/*  Написать программу, которая принимает на вход две строки (a и b) и сравнивает их.
    В результате сравнения в консоль должно быть выведено одно из сообщений: "Строки неидентичны" или "Строки идентичны" */
    
public class WordComparison {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

                        // Получаем на вход строки а и б
        System.out.print("Введите строку a:");
        String strA = sc.nextLine();
        System.out.print("Введите строку b:");
        String strB = sc.nextLine();
        sc.close();

                        // Сравниваем строки на идентичность
        if (strA.equals(strB)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }
}