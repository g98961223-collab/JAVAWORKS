//codechef problem DNA storage.

package College;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of test case:");
        int t = sc.nextInt();

        while (t-- > 0) {
         System.out.println("Enter the number:");
            int n = sc.nextInt();
            System.out.println("Enter the code like 00, 01, 10,11:");

            String s = sc.next();


            StringBuilder result = new StringBuilder();

            for (int i = 0; i < n; i += 2) {

                String pair = s.substring(i, i + 2);

                if (pair.equals("00"))
                    result.append('A');

                else if (pair.equals("01"))
                    result.append('T');

                else if (pair.equals("10"))
                    result.append('C');

                else if (pair.equals("11"))
                    result.append('G');
            }

            System.out.println(result.toString());
        }

        sc.close();
    }
}