import java.util.Scanner;


public class Aston2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Введите текст а: ");
        String a  = sc.nextLine();

        System.out.println("Введите текст b: ");
        String b = sc.nextLine();

        if (a.equals(b)){
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        sc.close();



    }
}
