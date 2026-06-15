// // progrm for find the root of a number
// import java.util.Scanner;
// public class Problem{
//     public static void main(String[]args){
//         Scanner sc= new Scanner(System.in);

//         System.out.println("Enter the Element: ");
//         int n= sc.nextInt();
//         double rel=Math.sqrt(n);
//         System.out.println("Number Root: "+rel);
//     }
// }
//
// Enter the number and print to 1 to given number
//  import java.util.*;
// public class Problem{
//   public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);
//     System.err.println("Enter the Number: ");
//     int rang=sc.nextInt();
//     int num=1;
//     while (num<=rang) {
//       System.err.println("0192CS2410"
//       +num+"");

//       num++;
//     }
//     System.err.println();
//     sc.close();
//   }
// }



//3D array print matrix form of array
// public class Problem{

//     public static void main(String[] args) {
//         int [][][]arr=new int [4][4][4];
//       int value=100;
//       for(int i=0; i<4;i++){
//         for(int j=0; j<4; j++){
//             for(int k=0; k<4; k++){
//                 arr[i][j][k]=value++;
//             }
//         }
//       }
//       for(int i=0; i<4; i++){
//         System.err.println("plane:"+(i+1)+":");
//           for(int j=0; j<4; j++){
//             for(int k=0; k<4; k++){
//                 System.err.print(arr[i][j][k]+"   ");
//             }
//             System.out.println();
//         }
//         System.err.println();
//       }
//     }
// }

// // write a program using all the method
// public class Problem {
//     // no parameter and no return value


//    //parameter with return value
//     void displaySum(int a, int b) {
//         int sum = a + b;
//         System.out.println("Sum is: " + sum);
//     }
//      //no parameter and  retuen value 
//     int getNumber() {
//         return 10;
//     }
//  // parameter 
//     int multiply(int x, int y) {

//         return x * y;
//     }
//     // static method
//     static void show(){
//         System.err.println("static method");

//     }
//     // non static method
//      void shows(){
//          System.err.println("non-static method");
//      }


//     // void printPrimes() {

//     //     int start = 10, end = 50;

//     //     for (int i = start; i <= end; i++) {

//     //         int count = 0;

//     //         for (int j = 1; j <= i; j++) {
//     //             if (i % j == 0) {
//     //                 count++;
//     //             }
//     //         }

//     //         if (count == 2) {
//     //          System.out.println(i + " is a Prime Number");
//     //       }
//     //     }
//     // }
      

//     public static void main(String[] args) {
//         show();
//         Problem obj = new Problem();
//         obj.shows();
//         obj.displaySum(5, 3);
//         int num = obj.getNumber();
//         //obj.printPrimes();
//         System.out.println("Returned number: " + num);
//         int result = obj.multiply(4, 6);
//         System.out.println("Multiplication result: " + result);
//     }
// }

// Count Frequency of element using method
public class Problem {

    static void countfrequency(int arr[]) {
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == -1)  // skip already counted elements
                continue;

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    arr[j] = -1;  // mark as counted
                }
            }

            System.out.println(arr[i] + " occurs " + count + " times");
        }
    }

    public static void main(String[] args) {
        int arr[] = {2, 2, 3, 4, 4, 6, 7};
        countfrequency(arr);
    }
}
