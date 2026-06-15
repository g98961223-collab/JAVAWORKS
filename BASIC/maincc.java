import java.util.*;

public class maincc {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       //System.err.println("enter t: ");
       // int T = sc.nextInt();

       // while (T-- > 0) {
            System.err.println("Enter value of x: ");
            int X = sc.nextInt();
            System.err.println("enter value of y: ");
            int Y = sc.nextInt();

            if (X > Y) {
                System.out.println("A");
            } else {
                System.out.println("B");
            }
       // }

        sc.close();
    }
}