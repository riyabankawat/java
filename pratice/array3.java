//  reverse array



// class array3 {
//     public static void main(String[] args) {
//         int[] arr = {1,2,34,5,67,78};
//         reverse(arr);
//         for(int i = 0; i< arr.length;i++){
//             System.out.print(arr[i] +" ");
//         }
//     }
//     public static void reverse(int[] arr){
//         int i = 0;
//         int j = arr.length-1;
//         while(i < j){
//             int temp = arr[i];
//             arr[i] = arr[j];
//             arr[j] = temp;
//             i++;
//             j--;
//         }
//     }
    
// }

// reverse in range 
import java.util.Scanner;
class array{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("number of elementss in array");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("array");
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = sc.nextInt();
        }

        int i = sc.nextInt();
        int j = sc.nextInt();
        Reverse(arr, i, j);
        for(int k =0; k< arr.length ; k++){
            System.out.print(arr[k] + " ");
        }
        sc.close();
    }

    public static void Reverse(int[] arr, int i , int j ){
        while (i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
      
    
 }
    
    
