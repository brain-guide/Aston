import java.util.Scanner;

public class Aston1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число а: ");
        int a = scanner.nextInt();
        System.out.print("Введите число b: ");
        int b = scanner.nextInt();

        if (a == b) {
            System.out.println(a + " = " + b);
        }  else if (a < b) {
            System.out.println(a + "<" + b);
        } else {
            System.out.println(a + ">" + b);
        }

        System.out.println("сложение " +  (a+b));
        System.out.println ("вычитание " +  (a-b));
        System.out.println ("деление "+ (a/b));
        System.out.println ("умножение " +  (a*b));


        scanner.close();
    }
}