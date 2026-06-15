// public class SumNum{
//     public static void main(String[] args) {
//         int a=23;
//         int b=44;
//         int sum= a+b;
//         System.out.println("sum:"+sum);
//     }
// }

// public class SumNum{
//     public static void main(String[] args) {
//         int a=222;
//         int b=22;
//         int sub=a-b;
//         System.out.println("subtracted num:"+sub);
//     }
// }
// import java.util.Scanner;
// public class SumNum{
// public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     System.out.println("Enter first num:");
//     int a=sc.nextInt();
//     System.out.println("Enter second num:");
//     int b=sc.nextInt();
//      int sum=a+b;
//      System.out.println("sum:"+sum);

//    sc.close();

//  }
// }

// import java.util.Scanner;
// public class SumNum{
// public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     System.out.println("Enter first num:");
//     int a=sc.nextInt();
//     System.out.println("Enter second num:");
//     int b=sc.nextInt();
//      int sub=a-b;
//      System.out.println("sub:"+sub);

//    sc.close();

//  }
// }
// import java.util.Scanner;
// public class SumNum{
// public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     System.out.println("Enter first num:");
//     int a=sc.nextInt();
//     System.out.println("Enter second num:");
//     int b=sc.nextInt();
//      int mux=a*b;
//      System.out.println("mux:"+mux);

//    sc.close();

//  }
// }
// import java.util.Scanner;
// public class SumNum{
// public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     System.out.println("Enter first num:");
//     int a=sc.nextInt();
//     System.out.println("Enter second num:");
//     int b=sc.nextInt();
//      int div=a/b;
//      System.out.println("div:"+div);

//    sc.close();

//  }
// }
// import java.util.Scanner;
// public class SumNum{
// public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     System.out.println("Enter first num:");
//     int a=sc.nextInt();
//     System.out.println("Enter second num:");
//     int b=sc.nextInt();
//      int mod=a%b;
//      System.out.println("mod:"+mod);

//    sc.close();

//  }
// }
// public class SumNum{
//     public static void main(String[] args) {
//         System.out.println("*");
//          System.out.println("**");
//           System.out.println("***");
//            System.out.println("****");
//             System.out.println("*****");
//              System.out.println("******");
//               System.out.println("*******");
//                System.out.println("******"); 
//                 System.out.println("*****");
//                  System.out.println("****");
//                   System.out.println("***");
//                    System.out.println("**");
//                     System.out.println("*");



//     }
// }
// public package BASIC;

// class SumNum {
//     public static void main(String[] args) {
//         int a=333;
//         long b=a;
//         System.out.println(b);
//     }

    
// }
// import java.util.*;
// //public package BASIC;

// class SumNum {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
           
//         System.out.println("Enter 1 num:");
//         Float a= sc.nextFloat();

//         System.out.println("Enter 2 num:");
//         int b=sc.nextInt();
//         System.out.print(b);

        
//       sc.close();
//     }

    
//}

// public class SumNum{
//   public static void main(String[] args) {
//     // int a=0;
//     // while (a<100) {
//     //   System.err.println("Hello");
//     //   a++;
      
//     // }

//     // int a=1;
//     // while(a<=100){
//     //   System.err.println(a);
//     //   a++;
//     // }
//     int a=100;
//     while(a>=1){
//       System.err.println(a);
//       a--;
//     }

    
//   }
// }

// print 1 to n number
// import java.util.*;
// public class SumNum{
//   public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);
//     int rang=sc.nextInt();
//     int num=1;
//     while (num<=rang) {
//       System.err.println(num+"");

//       num++;
//     }
//     System.err.println();
//     sc.close();
//   }
// }

// print sum of first n natural number
// import java.util.*;
// public class SumNum{
//   public static void main(String[] args) {
//     Scanner sc= new Scanner( System.in);
//     int n= sc.nextInt();
//     int sum=0;

//     int i=1;
//     while (i<=n) {
//       sum+=i;
//       i++;

      
//     }
//     System.err.println("sum is:"+sum);
   
    
//   }
// }

// import java.util.Scanner;

// public class SumNum  {
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         int rows, cols;

//         System.out.println("Enter the number of rows:");
//         rows = sc.nextInt();

//         System.out.println("Enter the number of column:");
//         cols = sc.nextInt();

//         int [][] A = new int[rows][cols];
//         int [][] B = new int[rows][cols];
//         int [][] sum = new int[rows][cols];

//         System.out.println("Enter the first matrix elements:");
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<cols; j++){
//                 A[i][j] = sc.nextInt();
//             }
//         }

//         System.out.println("Enter the second matrix elements:");
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<cols; j++){
//                 B[i][j] = sc.nextInt();
//             }
//         }

//         // Matrix Addition
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<cols; j++){
//                 sum[i][j] = A[i][j] + B[i][j];
//             }
//         }

//         System.out.println("Sum of matrices:");
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<cols; j++){
//                 System.out.print(sum[i][j] + " ");
//             }
//             System.out.println();
//         }

//         sc.close();
//     }
// }




//  import java.util.*;
// public class SumNum{
//   public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);
//     System.err.println("Enter the range of num if you want to print one to given range:");
//     int rang=sc.nextInt();
//     int num=1;
//     while (num<=rang) {
//       System.err.println(num+"");

//       num++;
//     }
//     System.err.println();
//     sc.close();
//   }
// }

// import java.util.*;
// public class SumNum{
//   public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);
//     System.err.println("Enter the range of num if you want to print one to given range:");
//     int rang=sc.nextInt();
//     int num=rang;
//     while (num>=1) {
//       System.err.println(num+"");

//       num--;
//     }
//     System.err.println();
//     sc.close();
//   }
// }

// import java.util.*;
// public class SumNum {

//   public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);

//     System.err.println("Enter the element: ");
//     int n=sc.nextInt();

//     if(n%2==0){
//       System.err.println("work"+n);
//     }
//     else{
//       System.err.println("not work");
//     }
//   }
// }


import java.util.*;

public class SumNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        //System.err.println("Enter the size of array: ");
        int n = sc.nextInt();

        // Input array
        //System.err.println("Enter element of array: ");
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target
        int target = sc.nextInt();

        // Two Sum logic (same as your C++ code)
        boolean found = false;

        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if(arr[i] + arr[j] == target) {
                    System.out.println(i + " " + j); // print indices
                    found = true;
                    break;
                }
            }
            if(found) break;
        }

        if(!found) {
            System.out.println("No solution found");
        }

        sc.close();
    }
}