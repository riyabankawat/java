package pratice;
import java.util.Arrays;

public class Selectionsort {
    public static void main(String[] args) {

    int[] nums = {64, 25, 12, 22, 11};
    int[] sortedArray = selectionSort(nums);
    System.out.println(Arrays.toString(sortedArray));

    
}
     
    public static int[] selectionSort(int[] nums) {
        int n = nums.length;

        for(int i = 0 ; i< n ; i++){
            int minIndex = i;

        for(int j = i+1 ; j < n ; j++){
            if(nums[j] < nums[minIndex]){
                minIndex = j;
            }
        }

        int temp = nums[i];
        nums[i] = nums[minIndex];
        nums[minIndex] = temp;
        }
        return nums;



    }
}