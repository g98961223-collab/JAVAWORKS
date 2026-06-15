// public class TwoDA {
//     public static void main(String[] args) {
//         int arr[][];
//         arr=new int [1][3];
//         arr[0][0]=4;
//         arr[0][1]=5;
//         arr[0][2]=7;

//         System.err.println("arr[0][0]:"+arr[0][0]);
//         System.err.println("arr[0][0]:"+arr[0][1]);
//         System.err.println("arr[0][0]:"+arr[0][2]);

//     }
    
// }
// public class TwoDA {

//     public static void main(String[] args) {
//         int arr[][]={{1,2},{3,4}};
//         for(int i=0; i<2; i++){
//             for(int j=0; j<2; j++){
//                 System.err.print(arr[i][j]+" ");
//             }
//                 System.err.println();
           
//         }
//     }
// }
// class TwoDA {
//     public int maximumWealth(int[][] accounts) {
//         int rich = 0;
//         for (int[] i : accounts) {
//             int sum = 0;
//             for (int money : i) {
//                 sum += money;
//             }
//             rich = Math.max(rich, sum);
//         }
//         return rich;
//     }
// }


/////////////////////// leetcode 1672
import java.util.Scanner;

public class TwoDA1672 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of customers (rows) and banks (columns)
        System.out.print("Enter number of customers (rows): ");
        int m = sc.nextInt();

        System.out.print("Enter number of banks (columns): ");
        int n = sc.nextInt();

        int[][] accounts = new int[m][n];

        // Input the grid
        System.out.println("Enter the account values:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                accounts[i][j] = sc.nextInt();
            }
        }

        // Find maximum wealth
        int maxWealth = 0;

        for (int i = 0; i < m; i++) {
            int currentWealth = 0;

            for (int j = 0; j < n; j++) {
                currentWealth += accounts[i][j];
            }

            if (currentWealth > maxWealth) {
                maxWealth = currentWealth;
            }
        }

        // Output result
        System.out.println("Richest customer's wealth: " + maxWealth);

        sc.close();
    }
}