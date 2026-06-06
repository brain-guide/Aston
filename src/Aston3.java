import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Aston3 {
    public static void main(String[] args){
        List<Integer> lst = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        for (int x : lst) {
            if (x % 2 == 0) {
                System.out.println(x);
            }
        }
    }
}
