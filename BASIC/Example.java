// difficulty level 928 code chef
// Find maximum in an Array
// Given a list of 
// N
// N integers, representing height of mountains. Find the height of the tallest mountain.

// Input:
// First line will contain 
// T
// T, number of testcases. Then the testcases follow.
// The first line in each testcase contains one integer, 
// N
// N.
// The following line contains 
// N
// N space separated integers: the height of each mountains.
// import java.util.Scanner;

// public class Example {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter number of test cases: ");
//         int T = sc.nextInt();

//         while (T-- > 0) {
//             System.out.print("Enter size of array: ");
//             int N = sc.nextInt();

//             int arr[] = new int[N];

//             System.out.println("Enter " + N + " elements:");
//             for (int i = 0; i < N; i++) {
//                 arr[i] = sc.nextInt();
//             }

//             int max = arr[0];

//             for (int i = 1; i < N; i++) {
//                 if (arr[i] > max) {
//                     max = arr[i];
//                 }
//             }

//             System.out.println("Maximum element: " + max);
//         }

//         sc.close();
//     }
// }
// // public class Example{
// //     public static void main(String[] args) {
// //          int a=10;
// //      while(a>=1){
// //       System.out.println(a);
// //       a--;
// //     }
// // }
// // }

// import java.util.Scanner;
// public class Example{
//     public static void main(String[] args) {
        
//     int num, reverse=0,remainder;
//     Scanner sc= new Scanner(System.in);
//     System.err.println("Enter an integer");
//     num=sc.nextInt();

//     while (num!=0) {
//         remainder=num%10;
//         reverse=reverse*10+remainder;
//         num=num/10;

        
//     }
//     System.out.println("reverse number"+reverse);


//     }
// }
// Jagged Array Jagged Array Jagged Array  Jagged Array Jagged Array Jagged Array Jagged Array
// import java.util.*;
// public class Example {

//     public static void main(String[] args) {
//         int [][]arr=new int [3][];
//         arr[0]=new int[]{1,2};
//         arr[1]=new int[]{3,4,5};
//         arr[2]=new int[]{6};
//         System.err.println("Jagged Array");
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[i].length; j++){
//                 System.err.print(arr[i][j]+" ");

//             }
//             System.err.println();
//         }

//     }
// }

// import java.util.*;
// public class Example {

//     public static void main(String[] args) {
//         float [][]arr=new float [3][];
//         arr[0]=new float[]{1.2f,2.5f};
//         arr[1]=new float[]{3.8f,4.8f,5.9f};
//         arr[2]=new float[]{6.99f};
//         System.err.println("Jagged Array");
//         for(int i=0; i<arr.length; i++){<arr[i].length; j++){
//                 System.err.print(arr[i][j]+" ");

//             }
//             for(int j=0; j
//             System.err.println();
//         }

//     }
// }
// import java.util.Scanner;

// public class Example  {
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


// // difficulty level 928 code chef
// import java.util.*;
// public class Example {

//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
        
//         System.out.println("Enter the number of test case:");
//         int t=sc.nextInt();

//         while(t-->0){
//             System.out.println("enter the number of element:");
//             int n=sc.nextInt();
//             int []arr=new int[n];
            
//             for(int i=0; i<n; i++){
//                 arr[i]=sc.nextInt();

//             }
        
//             int max= Integer .MIN_VALUE;
//             int secondMax=Integer.MIN_VALUE;
//             for(int i=0; i<n; i++){
//                 if(arr[i]>max){
//                     secondMax=max;
//                     max=arr[i];
//                 }
//                     else{
//                         if(arr[i]>secondMax && arr[i]!=max){
//                             secondMax=arr[i];

                       
//                         System.out.println(max+secondMax);
//                         }
                        
//                     }
//                     sc.close();
//                 }
//             }


       
//     }
// }
//3D array
// public class Example {

//     public static void main(String[] args) {
//         int [][][]arr=new int [4][4][4];
//       int value=10;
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
//                 System.err.print(arr[i][j][k]+" -:- ");
//             }
//             System.out.println();
//         }
//         System.err.println();
//       }
//     }
// }
//  import java.util.*;
// // import java.lang.*;
// // import java.io.*;

// class Example
// {
// 	public static void main (String[] args) 
// 	{
		
// 		Scanner sc=new Scanner(System.in);
		
// 		System.out.println("Enter the number of test case");
// 		int T=sc.nextInt();
		
// 		while(T-->0){
// 		    System.out.println("Enter size of Array:");
// 		    int n=sc.nextInt();
// 		    int arr[]=new int[n];
// 		     System.out.println("Enter the Element:"+n);
// 		     for(int i=0; i<n; i++){
// 		         arr[i]=sc.nextInt();
// 		     }
// 		     int max=0;
// 		     for(int i=1; i<n; i++){
// 		         if(arr[i]>max)
// 		         max=arr[i];
// 		     }
		
// 		System.out.println("maximum element:"+max);
//             }
//         sc.close();
// 	}
	
//  }
// Find maximum in 3D array
// public class Example {
//   public static void main(String[] args) {
//     int [][][] arr={{ {2, 3, 4},{4, 5, 6}},
//   {{7, 8 ,9},{10, 11, 23}
//   }
//  };
//  int max=arr[0][0][0];
//  for(int i=0; i<arr.length; i++){
//   for(int j=0; j<arr[i].length; j++){
//     for(int k=0; k<arr[i][j].length; k++){
//       if(arr[i][j][k]>max){
//         max=arr[i][j][k];
//       }

//     }
//   }
//  }
//  System.err.println("maximum: "+max);

//   }

  
//}
// public class Example {

//   public static void main(String[] args) {
//     double a=7, b=4;
//     double hyp=Math.sqrt(a*a+b*b);
//     System.err.println("Hypotenuse="+hyp);
//   }
// }

//  import java.util.*;
//  public class Example {
 
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     System.err.println("Enter the first value: ");
//     int a=sc.nextInt();
//      System.err.println("Enter the first value: ");
//     int b=sc.nextInt();
//     System.err.println("Enter the second value: ");
    
//     int hyp=Math.print(a*a+b*b);
//     System.err.println("Hyp: ="hyp);
//   }
//  }
// method program (user define)
//  import java.util.*;
//   public class Example {
 
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     System.err.println("Enter the first value: ");
//     int a=sc.nextInt();
//      System.err.println("Enter the first value: ");
//     int b=sc.nextInt();

//     int sum= Math.addExact(a, b);
//     int sub= Math.subtractExact(a, b);
//     int multi= Math.multiplyExact(a, b);
//     int div= Math.divideExact(a, b);
    
    
    
//     System.err.println(sum);
//     System.err.println(sub);
//     System.err.println(multi);
//     System.err.println(div);

//   }
// }
//  import java.util.Arrays;
// //import java.util.Arrays.*;
// public class Example {

//   public static void main(String[] args) {
//     int[]arr={12, 31, 56, 78, 89};
//     Arrays.sort(arr);
//     System.err.println("sorted Array: ");
//     for(int i=0; i<arr.length; i++){
//    System.err.println(arr[i]+" ");
//     }


//   }
// }
//import java.util.*;
// Date: 13 apl. 2026
// method no parameter and no retuen value
// public class Example {

//  // public static void main(String[] args) {
//   public static void main(String[] args) {
//         Example obj = new Example();
//         obj.printPrimes();
//     }
//     void printPrimes(){

//       int start=10, end=50;
//       for(int i=start; i<=end; i++){
//         int cout=0;
//         for(int j=1; j<=i; j++){
//           if(i%j==0){
//            cout++; 
//           }
//           if (cout==2){
//           System.out.println(i + " is a Prime Number");
//           }
//         }

//       }
//     }

//   }
// public class Example {

//     public static void main(String[] args) {
//         Example obj = new Example();
//         obj.printPrimes();
//     }

//     void printPrimes() {

//         int start = 10, end = 50;

//         for (int i = start; i <= end; i++) {

//             int count = 0;

//             for (int j = 1; j <= i; j++) {
//                 if (i % j == 0) {
//                     count++;
//                 }
//             }

//             if (count == 2) {
//              System.out.println(i + " is a Prime Number");
         
         
//     }     
        
//     }
// }
// }
// Armstrong number
// mwthod with parameter and not return value

// public class Example {

//     public static void main(String[] args) {

//         int num = 153;
//         int original = num;
//         int sum = 0;
//         int digits = 0;

        
//         int temp = num;
//         while (temp != 0) {
//             digits++;
//             temp /= 10;
//         }

//         temp = num;
//         while (temp != 0) {
//             int digit = temp % 10;
//             sum += Math.pow(digit, digits);
//             temp /= 10;
//         }

//         if (sum == original) {
//             System.out.println(num + " is an Armstrong Number");
//         } else {
//             System.out.println(num + " is NOT an Armstrong Number");
//         }
//     }
//
// public class Example {

//     void checkArmstrong(int num) {

//         int original = num, sum = 0;

//         while (num > 0) {
//             int digit = num % 10;
//             sum += digit * digit * digit; 
//             num /= 10;  
//         }

//         if (sum == original) {
//             System.out.println(original + " is an Armstrong Number");
//         } else {
//             System.out.println(original + " is NOT an Armstrong Number");
//         }
//     }

//     public static void main(String[] args) {
//         Example obj = new Example();
//         obj.checkArmstrong(407);
//     }
// }
// no parameter and no return value
// /public class Example {

  //   // Method with parameters and return value
  //   int addNumbers(int a, int b) {
  //       int sum = a + b;
  //       return sum;   // returning value
  //   }

  //   public static void main(String[] args) {
  //       Example obj = new Example();

  //       int result = obj.addNumbers(10, 20);  // method call
  //       System.out.println("Sum = " + result);
  //   }
  // }

//   public class Example {

//     int addNumbers(int a, int b) {
//         int sum = a + b;
//         return sum;   
//     }

//     public static void main(String[] args) {
//         Example obj = new Example();

//         int result = obj.addNumbers(10, 20);  // method call
//         System.out.println("Sum = " + result);
//     }
// }


//program for static method
// public class Example {

//     static void show(){
//         System.err.println("static method");
//     }
//         public static void main(String [] args){
//             show();
//         }

    
// }



// program using all the method
// public class Example {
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


//     void printPrimes() {
 
//         int start = 10, end = 50;

//         for (int i = start; i <= end; i++) {

//             int count = 0;

//             for (int j = 1; j <= i; j++) {
//                 if (i % j == 0) {
//                     count++;
//                 }
//             }

//             if (count == 2) {
//              System.out.println(i + " is a Prime Number");
//           }
//         }
//     }
      

//     public static void main(String[] args) {
//         show();
//         Example obj = new Example();
//         obj.shows();
//         obj.displaySum(5, 3);
//         int num = obj.getNumber();
//         obj.printPrimes();
//         System.out.println("Returned number: " + num);
//         int result = obj.multiply(4, 6);
//         System.out.println("Multiplication result: " + result);
//     }
// }


// import java.util.*;
// public class Example {

//     int calculatePower(int base, int exponent){

//         int result=1;
//         for(int i=1; i<=exponent; i++){
//             result= result*base;
//         }
//           return result;

//     }
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter base:");
//         int base=sc.nextInt();
//         System.out.print("Enter exponent:");
//          int exponent=sc.nextInt();

//          Example obj = new Example();
//          int Power=obj.calculatePower(base, exponent);
//          System.out.println("Output: "+Power);
//     }


// }

// Count Frequency of element using method
// public class Example {

//     static void countfrequncy(int arr[]){
//         for(int i=0; i<arr.length; i++){
//             int count=1;
//             if(arr[i]==-1)
//                 count++;

//             for(int j=i+1; j<arr.length; j++ ){
//                 if(arr[i]==arr[j]){
//                     count++;
//                     arr[j]=-1;
//                 }
//             }
//             System.out.println(arr[i]+"occurs"+ count +"times");
            


//         }
//     }
//     public static void main(String[] args) {
//         int arr[]={2, 3, 3,6, 7};
//         countfrequency(arr);
//     }
// }
// Count Frequency of element using method
public class Example {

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
        int arr[] = {2, 2, 4, 6, 7};
        countfrequency(arr);
    }
}