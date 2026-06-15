//  import java.util.Arrays;
//  public class sorting {
//     public static void main(String[] args) {
//         int arr[]={10, 30, 32, 45, 33 };
//         Arrays.sort(arr);
//         System.err.println("Sorted Array:");
//         for(int i=0; i<arr.length; i++){
//       System.err.print(arr[i]+" ");
//         }
//     }
    
// }


// Bubble Sort
import java.util.Arrays;

public class sorting {
public static void main(String[] args) {
    System.err.println("Enter array");
   int arr[]={4, 7, 2, 1, 6, 9, 3, 0};
   for(int i=0; i<arr.length; i++){
    for(int j=i+1; j<arr.length; j++){
        int temp=0;
        // accending oder

        // if(arr[i]>arr[j]){
        //     temp=arr[i];
        //     arr[i]=arr[j];
        //     arr[j]=temp;

        // }
         // deaccending oder

        if(arr[i]>arr[j]){
            temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;

        }
    }
    
    System.err.print(arr[i]+" ");
        
   } 
 }
    
}