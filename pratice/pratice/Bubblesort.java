package pratice;
import java.util.Arrays;

public class Bubblesort {
    
    public static void main(String[] args) {

        int[] nums = {64, 25, 12, 22, 11};
        int[] sortedArray = bubbleSort(nums);
        System.out.println(Arrays.toString(sortedArray));
    }
    public static int[] bubbleSort(int[] nums) {

        int n = nums.length;
        boolean swapped = false;

        for(int i = 0 ; i < n -1; i++){
            for(int j = 0 ; j < n-i-1 ; j++){
                if(nums[j] > nums[j +1]){
                    int temp = nums[j + 1];
                    nums[j + 1] = nums[j];
                    nums[j] = temp;

                    swapped = true;
                }
            }
            if( !swapped) break;
        }
        return nums;

    }
}